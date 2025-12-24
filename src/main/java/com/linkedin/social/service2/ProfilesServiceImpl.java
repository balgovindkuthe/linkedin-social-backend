package com.linkedin.social.service2;

import com.linkedin.social.dto.ProfileRequest;
import com.linkedin.social.entity.Profile;
import com.linkedin.social.entity.Users;
import com.linkedin.social.repository.ProfileRepository;
import com.linkedin.social.repository.UsersRepository;
import com.linkedin.social.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfilesServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final UsersRepository usersRepository;

    private Users getCurrentUser() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return usersRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public Profile getMyProfile() {
        Users user = getCurrentUser();

        return profileRepository.findByUser(user)
                .orElse(null);
    }

    @Override
    public Profile updateMyProfile(ProfileRequest request) {

        Users user = getCurrentUser();

        Profile profile = profileRepository.findByUser(user)
                .orElse(Profile.builder().user(user).build());

        profile.setFullName(request.getFullName());
        profile.setHeadline(request.getHeadline());
        profile.setBio(request.getBio());
        profile.setLocation(request.getLocation());

        return profileRepository.save(profile);
    }
}
