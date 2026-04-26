package com.helpinghands_backendd.service;

import com.helpinghands_backendd.entity.User;
import com.helpinghands_backendd.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public User register(User user){
        return userRepository.save(user);
    }

    public User login(String email,String password){

        User user = userRepository.findByEmail(email).orElse(null);

        if(user != null && user.getPassword().equals(password)){
            return user;
        }

        return null;
    }
}