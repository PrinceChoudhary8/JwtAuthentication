package com.security.authentication.Service;



import com.security.authentication.Dto.ThirdPartyResponse;


public interface ThirdPartAPiCallService {

  
  ThirdPartyResponse getresponse(String uri, String key);
  
}
