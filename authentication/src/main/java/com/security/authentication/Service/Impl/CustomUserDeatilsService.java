package com.security.authentication.Service.Impl;

import java.util.List;


import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.security.authentication.Entity.UserEntity;
import com.security.authentication.Repository.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CustomUserDeatilsService  implements UserDetailsService {

  private final UserRepository userRepository;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    // TODO Auto-generated method stub


      UserEntity user=   userRepository.findByEmail(username).orElseThrow(()->  new UsernameNotFoundException(username));

           
     UserDetails users = new org.springframework.security.core.userdetails.User(

    user.getEmail(),
    user.getPassword(),
    List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))

);

   

     return users;
     

  
                                    
                              
    
  }
  
}
