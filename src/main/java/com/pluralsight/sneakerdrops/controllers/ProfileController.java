package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.security.User;
import com.pluralsight.sneakerdrops.security.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/profile")
public class ProfileController {
    private final UserService userService;

    public ProfileController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    // Needs a valid token. Without one the answer is 401
    @PreAuthorize("isAuthenticated()")
    public User getProfile(Principal principal) {
        return userService.getByUserName(principal.getName());
    }
}
