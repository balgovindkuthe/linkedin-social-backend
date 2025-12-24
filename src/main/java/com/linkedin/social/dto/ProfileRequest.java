package com.linkedin.social.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfileRequest {

    private String fullName;
    private String headline;
    private String bio;
    private String location;
}
