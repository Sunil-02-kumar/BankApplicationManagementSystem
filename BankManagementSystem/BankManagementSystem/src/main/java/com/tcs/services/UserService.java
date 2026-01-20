package com.tcs.services;

import com.tcs.Entity.User;

public interface UserService {
    User getMyDetails(String email);
    User updateMyDetails(String email, User updatedUser);
}

