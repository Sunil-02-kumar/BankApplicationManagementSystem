package com.tcs.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.Entity.User;
import com.tcs.services.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/me")
    public User getMyProfile(Authentication authentication) {
        return userService.getMyDetails(authentication.getName());
    }

    @PutMapping("/update")
    public User updateMyProfile( 
            Authentication authentication,
            @RequestBody User user) {

        return userService.updateMyDetails(authentication.getName(), user);
    }
}

