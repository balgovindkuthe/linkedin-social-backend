package com.linkedin.social.controller;

import com.linkedin.social.dto.ProfileRequest;
import com.linkedin.social.entity.Profile;
import com.linkedin.social.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping("/me")
    public Profile getMyProfile() {
        return profileService.getMyProfile();
    }

    @PostMapping("/update")
    public Profile updateProfile(@RequestBody ProfileRequest request) {
        return profileService.updateMyProfile(request);
    }
}
