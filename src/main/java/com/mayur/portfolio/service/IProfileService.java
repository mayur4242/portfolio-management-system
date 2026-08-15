package com.mayur.portfolio.service;

import com.mayur.portfolio.dto.ProfileRequest;
import com.mayur.portfolio.dto.ProfileResponse;

public interface IProfileService {

    ProfileResponse getProfile();

    ProfileResponse createProfile(ProfileRequest profileRequest);

    ProfileResponse updateProfile(ProfileRequest profileRequest);
}
