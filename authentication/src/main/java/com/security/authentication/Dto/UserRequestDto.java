package com.security.authentication.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDto {

  private String fullname;

  
  private String email;
  private String password;
  
}
