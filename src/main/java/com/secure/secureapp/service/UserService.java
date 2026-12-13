package com.secure.secureapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.secure.secureapp.model.User;
import com.secure.secureapp.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User login(User user) {

        User existingUser = userRepository.findByUsername(user.getUsername());

        if (existingUser != null &&
                existingUser.getPassword().equals(user.getPassword())) {

            return existingUser;
        }

        return null;
    }

    public User register(User user) {
        return userRepository.save(user);
    }
}