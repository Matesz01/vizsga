package com.vizsga.lumi.service;

import com.vizsga.lumi.dto.request.ResendCodeRequest;
import com.vizsga.lumi.dto.request.VerifyEmailRequest;
import com.vizsga.lumi.model.TwoFactorCode;
import com.vizsga.lumi.model.user.User;
import com.vizsga.lumi.repository.twoFactorCode.TwoFactorCodeRepository;
import com.vizsga.lumi.repository.twoFactorCode.TwoFactorCodeStoredRepository;
import com.vizsga.lumi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VerificationService {

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final int CODE_VALID_MINUTES = 15;

    private final UserRepository userRepository;
    private final TwoFactorCodeRepository codeRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    private final TwoFactorCodeStoredRepository storedCodeRepository;

    // új kód generálása, titkosított mentése és elküldése emailben
    @Transactional
    public void issueCode(User user) {
        storedCodeRepository.invalidateActiveCodes(user.getId(), LocalDateTime.now());

        String code = String.format("%06d", RANDOM.nextInt(1_000_000));

        TwoFactorCode entity = TwoFactorCode.builder()
                .user(user)
                .codeHash(passwordEncoder.encode(code))
                .expiresAt(LocalDateTime.now().plusMinutes(CODE_VALID_MINUTES))
                .isDeleted(false)
                .build();
        codeRepository.save(entity);

        emailService.sendVerificationEmail(user.getEmail(), user.getFirstName(), code);
    }

    @Transactional
    public void verify(VerifyEmailRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .filter(u -> !Boolean.TRUE.equals(u.getIsDeleted()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Hibás email vagy kód"));

        if (Boolean.TRUE.equals(user.getEmailVerified())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A fiók már aktiválva van");
        }

        TwoFactorCode stored = codeRepository
                .findByUserIdAndIsDeletedFalse(user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Nincs érvényes kód, kérj újat"));

        if (stored.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A kód lejárt, kérj újat");
        }
        if (!passwordEncoder.matches(request.getCode(), stored.getCodeHash())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Hibás email vagy kód");
        }


        stored.setIsDeleted(true);
        stored.setDeletedAt(LocalDateTime.now());
        user.setEmailVerified(true);
    }

    @Transactional
    public void resend(ResendCodeRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .filter(u -> !Boolean.TRUE.equals(u.getIsDeleted()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen felhasználó"));

        if (Boolean.TRUE.equals(user.getEmailVerified())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A fiók már aktiválva van");
        }
        issueCode(user);
    }
}