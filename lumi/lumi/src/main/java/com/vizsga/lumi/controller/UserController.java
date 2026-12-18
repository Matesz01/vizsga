package com.vizsga.lumi.controller;

import com.vizsga.lumi.dto.request.CreateUserRequest;
import com.vizsga.lumi.dto.response.UserResponse;
import com.vizsga.lumi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@Valid @RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping
    public List<UserResponse> getAll() {
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable Integer id) {
        return userService.getById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        userService.softDelete(id);
    }

    @PatchMapping("/ban/{id}")
    public  void banUser(@PathVariable Integer id) {userService.banUser(id);}

    @PatchMapping("/unban/{id}")
    public  void unBanUser(@PathVariable Integer id) {userService.unBanUser(id);}


    @PatchMapping("/restore/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void restore(@PathVariable Integer id) {
        userService.restoreUser(id);
    }
}