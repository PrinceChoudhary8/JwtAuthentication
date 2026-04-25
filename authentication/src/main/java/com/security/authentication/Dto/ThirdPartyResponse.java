package com.security.authentication.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ThirdPartyResponse {

    private String title;
    private String date;
    private String explanation;
    private String url;
  
}
