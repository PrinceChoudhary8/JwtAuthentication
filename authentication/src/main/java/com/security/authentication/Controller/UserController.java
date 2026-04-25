package com.security.authentication.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.security.authentication.Dto.UserRequestDto;
import com.security.authentication.Dto.UserResponseDto;
import com.security.authentication.Service.UserService;

@RestController
@RequestMapping("/auth")
public class UserController {


  @Autowired
  private UserService userService;


  @PostMapping("/register")

public ResponseEntity<UserResponseDto> createUser(@RequestBody UserRequestDto userRequestDto){

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.saveuser(userRequestDto));
}



@GetMapping("/users")

public ResponseEntity<List<UserResponseDto>> getAllusers(){
  
 return  ResponseEntity.ok(userService.getalluser());
 

}


@GetMapping("/user/email/{emailid}")

public ResponseEntity<UserResponseDto> getUsersByEmail(@PathVariable("emailid") String email ){
  
 return  ResponseEntity.ok(userService.getuserByEmail(email));
 

}
  
}
