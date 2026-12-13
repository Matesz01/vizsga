package com.vizsga.lumi.service;

import com.vizsga.lumi.dto.request.CreateUserRequest;
import com.vizsga.lumi.dto.request.LoginRequest;
import com.vizsga.lumi.dto.response.UserResponse;
import com.vizsga.lumi.model.user.Role;
import com.vizsga.lumi.model.user.User;
import com.vizsga.lumi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final VerificationService verificationService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ez az email már foglalt: " + request.getEmail());
        }
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ez a felhasználónév már foglalt: " + request.getUsername());
        }
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ez a telefonszám már foglalt: "+request.getPhoneNumber());
        }

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .username(request.getUsername())
                .phoneNumber(request.getPhoneNumber())
                .bornDate(request.getBornDate().atStartOfDay())
                .gender(request.getGender())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .profilePicture("default.png")
                .role(Role.USER)
                .emailVerified(false)
                .isBanned(false)
                .isDeleted(false)
                .build();

        User saved = userRepository.save(user);
        verificationService.issueCode(saved);   // aktiváló email küldése
        return toResponseDto(saved);
    }

    @Transactional(readOnly = true)
    public UserResponse login(LoginRequest request) {
        String identifier = request.getIdentifier().trim();

        // először email alapján keres, ha nincs találat, felhasználónév alapján
        User user = userRepository.findByEmail(identifier)
                .or(() -> userRepository.findByUsername(identifier))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Nincs ilyen felhasználó."));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Hibás jelszó.");
        }
        if (!Boolean.TRUE.equals(user.getEmailVerified())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "A fiók még nincs aktiválva. Add meg az emailben kapott kódot.");
        }
        if (Boolean.TRUE.equals(user.getIsDeleted()) || Boolean.TRUE.equals(user.getIsBanned())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Ez a fiók nem használható.");
        }

        return toResponseDto(user);
    }
    @Transactional(readOnly = true)
    public List<UserResponse> getAll() {
        return userRepository.findAllByIsDeletedFalse().stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponse getById(Integer id) {
        return toResponseDto(findActiveUser(id));
    }

    @Transactional
    public void softDelete(Integer id) {
        User user = findActiveUser(id);
        user.setIsDeleted(true);
        user.setDeletedAt(LocalDateTime.now());
    }
    @Transactional
    public void banUser(Integer id){
        User user = findActiveUser(id);
        user.setIsBanned(true);
        user.setIsDeleted(true);
        user.setDeletedAt(LocalDateTime.now());
    }
    @Transactional
    public void unBanUser(Integer id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen felhasználó: " + id));

        user.setIsBanned(false);
        user.setIsDeleted(false);
        user.setDeletedAt(null);
    }

    @Transactional
    public void restoreUser(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen felhasználó: " + id));
        user.setIsDeleted(false);
        user.setDeletedAt(null);
    }

    private User findActiveUser(Integer id) {
        return userRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nincs ilyen felhasználó: " + id));
    }

    private UserResponse toResponseDto(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .username(user.getUsername())
                .phoneNumber(user.getPhoneNumber())
                .bornDate(user.getBornDate().toLocalDate())
                .gender(user.getGender())
                .profilePicture(user.getProfilePicture())
                .role(user.getRole())
                .emailVerified(user.getEmailVerified())
                .build();
    }
}