package com.security.authentication.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.authentication.configurers.userdetails.UserDetailsAwareConfigurer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.security.authentication.Secuirty.JwtFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
  @Autowired
    private JwtFilter jwtFilter;
  @Bean
  public SecurityFilterChain securityFilterChain( HttpSecurity http) throws Exception{

    http.csrf(csrf -> csrf.disable())
        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(auth ->
                       auth.requestMatchers("/auth/login","/auth/register").permitAll()
                          .requestMatchers("/auth/users").hasRole("ADMIN")
                         .requestMatchers("/auth/callapi").hasRole("USER")
                           .requestMatchers("/auth/user/email/**").hasAnyRole("ADMIN", "USER")
                           .anyRequest().authenticated()
        ) //.httpBasic(Customizer.withDefaults());
       // .formLogin(Customizer.withDefaults()); // returns to the login page for unauthorize request
       .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class );

          
      
        


        return   http.build();


   


  }




  // @Bean
  // public  UserDetailsService userDetailsService(){
 
  //   UserDetails user = User.builder()
  //                         .username("prince")
  //                         .password(passwordEncoder().encode("pass@123"))
  //                         .roles("USER")
  //                         .build();


  //    UserDetails admin = User.builder()
  //                         .username("priya")
  //                         .password(passwordEncoder().encode("pass@123"))
  //                         .roles("ADMIN")
  //                         .build();
  

  //   return new InMemoryUserDetailsManager(user , admin);
                            

  // }


  @Bean
 public  PasswordEncoder passwordEncoder(){

        return new BCryptPasswordEncoder();
  }


  @Bean
   public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception{

    return  config.getAuthenticationManager();
   }
  
}

