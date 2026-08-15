package com.mayur.portfolio.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProfileResponse {
    private Long id;

    private String fullName;

    private String designation;

    private String bio;

    private String about;

    private String email;

    private String phone;

    private String location;

    private String linkedinUrl;

    private String gitHubUrl;

    private String portfolioUrl;

    private String profileImageUrl;

    private String resumeUrl;

}
