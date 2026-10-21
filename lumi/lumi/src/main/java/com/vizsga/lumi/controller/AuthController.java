package com.vizsga.lumi.controller;

import com.vizsga.lumi.dto.request.LoginRequest;
import com.vizsga.lumi.dto.request.ResendCodeRequest;
import com.vizsga.lumi.dto.request.VerifyEmailRequest;
import com.vizsga.lumi.dto.response.UserResponse;
import com.vizsga.lumi.service.UserService;
import com.vizsga.lumi.service.VerificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.Map;

@RestController

@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final VerificationService verificationService;
    @PostMapping("/login")
    public UserResponse login(@Valid @RequestBody LoginRequest request) {
        return userService.login(request);
    }



    @PostMapping("/verify-email")
    public ResponseEntity<Map<String, String>> verifyEmail(@Valid @RequestBody VerifyEmailRequest request) {
        verificationService.verify(request);

        return ResponseEntity.ok(Map.of("message", "A fiók sikeresen aktiválva"));
    }

    @PostMapping("/resend-code")
    public ResponseEntity<Map<String, String>> resendCode(@Valid @RequestBody ResendCodeRequest request) {
        verificationService.resend(request);
        return ResponseEntity.ok(Map.of("message", "Új kódot küldtünk az email címedre"));
    }

}