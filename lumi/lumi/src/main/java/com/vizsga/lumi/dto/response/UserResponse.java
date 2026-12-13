package com.vizsga.lumi.dto.response;

import com.vizsga.lumi.model.user.Gender;
import com.vizsga.lumi.model.user.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class UserResponse {
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private String username;
    private String phoneNumber;
    private LocalDate bornDate;
    private Gender gender;
    private String profilePicture;
    private Role role;
    private Boolean emailVerified;
}