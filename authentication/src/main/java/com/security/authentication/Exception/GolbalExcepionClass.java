package com.security.authentication.Exception;

import java.sql.Date;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.security.authentication.Dto.ErrorResponse;

@RestControllerAdvice
public class GolbalExcepionClass {

 
  @ExceptionHandler(UsernameNotFoundException.class)
  public ResponseEntity<ErrorResponse> EcxptionHandlerMethod( Exception e){


   ErrorResponse err = new ErrorResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND, e.getMessage());
    
    
   return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(err);

    
  }
  
}
