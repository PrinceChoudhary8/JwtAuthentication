package com.security.authentication.Service.Impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.security.authentication.Config.SecurityConfig;
import com.security.authentication.Dto.UserRequestDto;
import com.security.authentication.Dto.UserResponseDto;
import com.security.authentication.Entity.Role;
import com.security.authentication.Entity.UserEntity;
import com.security.authentication.Repository.UserRepository;
import com.security.authentication.Service.UserService;

@Service
public class UserServiceImpl implements UserService {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private SecurityConfig securityConfig;

  @Override
  public UserResponseDto saveuser(UserRequestDto userRequestDto) {

        UserEntity user = UserEntity.builder()
                                    .fullname(userRequestDto.getFullname())
                                    .email(userRequestDto.getEmail())
                                    .password(securityConfig.passwordEncoder().encode(userRequestDto.getPassword()))
                                    .role(userRequestDto.getEmail().toLowerCase().endsWith("@authflow.com")?Role.ADMIN:Role.USER)
                                    //.password(userRequestDto.getPassword())
                                    .build();

      UserEntity newuser= userRepository.save(user);

      return UserResponseDto.builder().fullname(newuser.getFullname()).email(newuser.getEmail()).build();

  }

  @Override
  public List<UserResponseDto> getalluser() {
   
       List<UserEntity> userEntities= userRepository.findAll();

        List<UserResponseDto> userdeatils= userEntities.stream().map(users-> new UserResponseDto(users.getFullname(), users.getEmail())).collect(Collectors.toList());


        return userdeatils;
  }

  @Override
  public UserResponseDto getuserByEmail(String email) {

    System.out.println("filtyer by email :"+email);
 
   UserEntity user = userRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("User doest not exist with this email id"));

   return UserResponseDto.builder().fullname(user.getFullname()).email(user.getEmail()).build();


  }

  
}
