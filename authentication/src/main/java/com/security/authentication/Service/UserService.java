package com.security.authentication.Service;

import java.util.List;

import com.security.authentication.Dto.UserRequestDto;
import com.security.authentication.Dto.UserResponseDto;

public interface UserService {
 

   UserResponseDto saveuser(UserRequestDto userRequestDto);

 List< UserResponseDto >getalluser();

  UserResponseDto getuserByEmail(String email);




  
} 