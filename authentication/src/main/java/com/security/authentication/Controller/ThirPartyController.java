package com.security.authentication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;
import com.security.authentication.Dto.ThirdPartyResponse;
import com.security.authentication.Service.ThirdPartAPiCallService;



@RestController
@RequestMapping("/auth")
public class ThirPartyController {


  @Autowired
  ThirdPartAPiCallService thirdPartAPiCallService;



  @Value("${api.key}")
  private String apiKey;

  @Value("${api.url}")
  private String uri;

  @GetMapping("/callapi")
   public ResponseEntity<ThirdPartyResponse> getdata(){

 return ResponseEntity.status(HttpStatus.OK).body(thirdPartAPiCallService.getresponse(uri,apiKey));

   }
  
}
