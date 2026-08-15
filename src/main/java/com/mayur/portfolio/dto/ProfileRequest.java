package com.mayur.portfolio.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileRequest {

    @NotBlank
    private String fullName;

    @NotBlank
    private String designation;

    private String bio;

    @Email
    private String email;

    private String phone;

    private String location;

    private String linkedinUrl;

    private String githubUrl;

    private String profileImageUrl;

    private String portfolioUrl;

    private String resumeUrl;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
