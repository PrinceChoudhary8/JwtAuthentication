package com.security.authentication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.couchbase.CouchbaseProperties.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.authentication.Dto.LoginResponseDto;
import com.security.authentication.Dto.UserRequestDto;
import com.security.authentication.Secuirty.JwtUtil;





@RestController
@RequestMapping("/auth")
public class LoginController {

  @Autowired
 private AuthenticationManager authenticationManager;

 @Autowired
 private JwtUtil jwtUtil;

@PostMapping("/login")
public ResponseEntity<String> loginUser(@RequestBody UserRequestDto userRequestDto){
 
 
 
  org.springframework.security.core.Authentication auth = authenticationManager.authenticate(

    new UsernamePasswordAuthenticationToken(userRequestDto.getEmail(), userRequestDto.getPassword())
  );

  
  String token = jwtUtil.generateToken(auth.getName());

  return ResponseEntity.ok(token);

  

}
  
}
