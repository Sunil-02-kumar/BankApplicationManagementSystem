package com.tcs.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.Entity.User;
import com.tcs.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User getMyDetails(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public User updateMyDetails(String email, User updatedUser) {

        User existingUser = userRepository.findByEmail(email);

        existingUser.setFullName(updatedUser.getFullName());
        existingUser.setPhoneNo(updatedUser.getPhoneNo());

        return userRepository.save(existingUser);
    }
}

