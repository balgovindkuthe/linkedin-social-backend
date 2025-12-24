package com.linkedin.social.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "profiles")
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    private String headline;

    private String bio;

    private String location;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;
}
