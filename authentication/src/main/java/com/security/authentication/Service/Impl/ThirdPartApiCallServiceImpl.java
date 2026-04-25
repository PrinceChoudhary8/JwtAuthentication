package com.security.authentication.Service.Impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.security.authentication.Dto.ThirdPartyResponse;
import com.security.authentication.Service.ThirdPartAPiCallService;

@Service
public class ThirdPartApiCallServiceImpl  implements ThirdPartAPiCallService {

  @Autowired
  private RestTemplate restTemplate;

  @Override
  public ThirdPartyResponse getresponse(String uri, String key ) {

    String findaluri = UriComponentsBuilder.fromUriString(uri).queryParam("api_key", key).toUriString();

      System.out.println("Here is url :"+findaluri);

        ThirdPartyResponse response= restTemplate.getForObject(findaluri,ThirdPartyResponse.class);
        

        return response;
    

      
  }
  
}
