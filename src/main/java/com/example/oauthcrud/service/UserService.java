package com.example.oauthcrud.service;

import com.example.oauthcrud.entity.User;
import com.example.oauthcrud.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User createUser(User userReq) {
        User user = userRepository.save(userReq);
        return user;
    }

    public List<User> getAllUser() {
        List<User> userList = userRepository.findAll();
        return userList;
    }
}
