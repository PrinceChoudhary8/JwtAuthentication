package com.security.authentication.Secuirty;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.security.authentication.Dto.UserRequestDto;
import com.security.authentication.Dto.UserResponseDto;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;


@Component
public class JwtUtil {


  
  private final  String secretkey;

  private final  Key signKeys;

  
  public JwtUtil(@Value("${app.jwt.secret}")String secretkey){
     
      if(secretkey==null || secretkey.length()<64){
        throw new IllegalArgumentException("Jwt Secret key must be at least 64 charachters for HS512");
      }
       this.secretkey= secretkey;
       this.signKeys = Keys.hmacShaKeyFor(secretkey.getBytes(StandardCharsets.UTF_8));

    }

/// genrate token 

public String  generateToken(String username){
   
  System.out.println(username);

    return Jwts.builder()
               .setId(UUID.randomUUID().toString())
               .setSubject(username)
              // .setIssuedAt(Date.from(LocalDateTime.now(ZoneId.systemDefault()).toInstant(null)))
               .setIssuedAt(new Date())
               .setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
              
               .signWith(signKeys)
               .compact();
               

  }


  // extract ALLclains 

  private Claims extractAllClaims(String token){

   return  Jwts.parserBuilder()
         .setSigningKey(signKeys)
         .build()
         .parseClaimsJws(token)
         .getBody();
         

         
  }




  public String extractUsername(String token){

    System.out.println("Token username: " + extractAllClaims(token).getSubject());

    return extractAllClaims(token).getSubject();

  }

  public String extractFullname(String token){
     Claims claims=  extractAllClaims(token);
     
    return  claims.get("fullName",String.class);
  }
 
  public String etractTypeofToken(String token){

    Claims claims= extractAllClaims(token);

    return claims.get("typ", String.class);
  }

  public boolean isTokenExpired(String token){

    Claims claims = extractAllClaims(token);

    if(claims.getExpiration().before(new Date())){
           
       return true;
    }
    return false;

  }

  public boolean isTokenValid(String token, UserDetails userDetails){
       
    String  username = extractUsername(token);

    return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
  }


  

}

  




  

