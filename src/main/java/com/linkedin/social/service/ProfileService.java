package com.linkedin.social.service;

import com.linkedin.social.dto.ProfileRequest;
import com.linkedin.social.entity.Profile;

public interface ProfileService {

    Profile getMyProfile();

    Profile updateMyProfile(ProfileRequest request);
}
