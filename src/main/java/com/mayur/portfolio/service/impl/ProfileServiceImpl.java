package com.mayur.portfolio.service.impl;

import com.mayur.portfolio.dto.ProfileRequest;
import com.mayur.portfolio.dto.ProfileResponse;
import com.mayur.portfolio.entity.Profile;
import com.mayur.portfolio.exception.ResourceNotFoundException;
import com.mayur.portfolio.repository.IProfileRepository;
import com.mayur.portfolio.service.IProfileService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProfileServiceImpl implements IProfileService {

    private final IProfileRepository profileRepository;


    @Override
    public ProfileResponse getProfile() {

        Profile profile = profileRepository.findById(1L)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));;

        return ProfileResponse.builder()
                .id(profile.getId())
                .fullName(profile.getFullName())
                .designation(profile.getDesignation())
                .email(profile.getEmail())
                .phone(profile.getPhone())
                .location(profile.getLocation())
                .linkedinUrl(profile.getLinkedinUrl())
                .gitHubUrl(profile.getGitHubUrl())
                .portfolioUrl(profile.getPortfolioUrl())
                .profileImageUrl(profile.getProfileImageUrl())
                .resumeUrl(profile.getResumeUrl())
                .build();
    }

    @Override
    public ProfileResponse createProfile(ProfileRequest profileRequest) {

        if (profileRepository.findFirstByOrderByIdAsc().isPresent()) {
            throw new IllegalStateException("Profile already exists");
        }

        Profile profile = getProfile(profileRequest);

        Profile saveProfile = profileRepository.save(profile);

        return ProfileResponse.builder()
                .id(saveProfile.getId())
                .fullName(saveProfile.getFullName())
                .designation(saveProfile.getDesignation())
                .bio(saveProfile.getBio())
                .email(saveProfile.getEmail())
                .phone(saveProfile.getPhone())
                .location(saveProfile.getLocation())
                .linkedinUrl(saveProfile.getLinkedinUrl())
                .gitHubUrl(saveProfile.getGitHubUrl())
                .portfolioUrl(saveProfile.getPortfolioUrl())
                .profileImageUrl(saveProfile.getProfileImageUrl())
                .resumeUrl(saveProfile.getResumeUrl())
                .build();
    }

    @Override
    public ProfileResponse updateProfile(ProfileRequest profileRequest) {

        Profile profile = profileRepository.findFirstByOrderByIdAsc()
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));

        profile.setFullName(profileRequest.getFullName());
        profile.setDesignation(profileRequest.getDesignation());
        profile.setBio(profileRequest.getBio());
        profile.setEmail(profileRequest.getEmail());
        profile.setPhone(profileRequest.getPhone());
        profile.setLocation(profileRequest.getLocation());
        profile.setLinkedinUrl(profileRequest.getLinkedinUrl());
        profile.setGitHubUrl(profileRequest.getGithubUrl());
        profile.setPortfolioUrl(profileRequest.getPortfolioUrl());
        profile.setProfileImageUrl(profileRequest.getProfileImageUrl());
        profile.setResumeUrl(profileRequest.getResumeUrl());

        Profile updatedProfile = profileRepository.save(profile);

        return ProfileResponse.builder()
                .id(updatedProfile.getId())
                .fullName(updatedProfile.getFullName())
                .designation(updatedProfile.getDesignation())
                .bio(updatedProfile.getBio())
                .email(updatedProfile.getEmail())
                .phone(updatedProfile.getPhone())
                .location(updatedProfile.getLocation())
                .linkedinUrl(updatedProfile.getLinkedinUrl())
                .gitHubUrl(updatedProfile.getGitHubUrl())
                .portfolioUrl(updatedProfile.getPortfolioUrl())
                .profileImageUrl(updatedProfile.getProfileImageUrl())
                .resumeUrl(updatedProfile.getResumeUrl())
                .build();
    }

    private static Profile getProfile(ProfileRequest profileRequest) {
        Profile profile = new Profile();

        profile.setFullName(profileRequest.getFullName());
        profile.setDesignation(profileRequest.getDesignation());
        profile.setBio(profileRequest.getBio());
        profile.setEmail(profileRequest.getEmail());
        profile.setPhone(profileRequest.getPhone());
        profile.setLocation(profileRequest.getLocation());
        profile.setLinkedinUrl(profileRequest.getLinkedinUrl());
        profile.setGitHubUrl(profileRequest.getGithubUrl());
        profile.setPortfolioUrl(profileRequest.getPortfolioUrl());
        profile.setProfileImageUrl(profileRequest.getProfileImageUrl());

        System.out.println(profileRequest);
        System.out.println("Resume: " + profileRequest.getResumeUrl());
        System.out.println("Image: " + profileRequest.getProfileImageUrl());
        return profile;
    }
}
