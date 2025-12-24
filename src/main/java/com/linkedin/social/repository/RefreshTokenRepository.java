package com.linkedin.social.repository;

import com.linkedin.social.entity.RefreshToken;
import com.linkedin.social.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    void deleteByUser(Users users);

}
