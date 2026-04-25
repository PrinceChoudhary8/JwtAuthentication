package com.security.authentication.Secuirty;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.security.authentication.Service.Impl.CustomUserDeatilsService;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component 
public class JwtFilter extends OncePerRequestFilter {

   @Autowired
   private JwtUtil jwtUtil;

   @Autowired 
   private CustomUserDeatilsService customUserDeatilsService;


  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
      throws ServletException, IOException {

      

         String header = request.getHeader("Authorization");

        
         if(header==null){

                 filterChain.doFilter(request, response);
                 return ;
         }
         if(!header.startsWith("Bearer ")){
          response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
          response.getWriter().write("{\"error\": \"Invalid header format. Use 'Bearer <token>'\"}");
          return;
         }  

        String token = header.substring(7);
         


        try{
                   
            
             String username = jwtUtil.extractUsername(token);
             System.out.println("here is the jwtfilter username "+ username);


              if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null ){

                UserDetails users = customUserDeatilsService.loadUserByUsername(username);
                System.out.println("whihe userdeatils user is getting compare "+users.getUsername());
                  System.out.println("whihe userdeatils user role  "+users.getAuthorities());
                if(jwtUtil.isTokenValid(token, users)){

                  UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(

                    users, null , users.getAuthorities()
                  );

                  authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                  SecurityContextHolder.getContext().setAuthentication(authenticationToken);

                }
              }
                  filterChain.doFilter(request, response);



        }
        catch(ExpiredJwtException e){

          response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Token has expired. Please login again.\"}");
            // Note: We DO NOT call filterChain.doFilter() here because we want to block the request.

        }
        catch (io.jsonwebtoken.JwtException e) {
    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
    response.getWriter().write("{\"error\": \"Invalid Token\"}");
    return;
        
  }

    

         
  }
  
}
