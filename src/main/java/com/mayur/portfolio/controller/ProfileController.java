package com.mayur.portfolio.controller;

import com.mayur.portfolio.dto.ProfileRequest;
import com.mayur.portfolio.dto.ProfileResponse;
import com.mayur.portfolio.service.impl.ProfileServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileServiceImpl profileService;

    @GetMapping
    private ResponseEntity<ProfileResponse> getProfile() {

        return ResponseEntity.ok(profileService.getProfile());
    }

    @PostMapping("/create")
    private ResponseEntity<ProfileResponse> createProfile(@Valid @RequestBody ProfileRequest profileRequest){
        return ResponseEntity.ok(profileService.createProfile(profileRequest));
    }

    @PutMapping("/update")
    private ResponseEntity<ProfileResponse> updateProfile(@Valid @RequestBody ProfileRequest profileRequest){
        return  ResponseEntity.ok(profileService.updateProfile(profileRequest));
    }

}
