package com.vedprtpsingh.userservice.services.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vedprtpsingh.userservice.entities.User;
import com.vedprtpsingh.userservice.exceptions.ResoureNotFoundException;
import com.vedprtpsingh.userservice.repositories.UserRepository;
import com.vedprtpsingh.userservice.services.UserService;
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public User deleteUser(String userID) {
        // TODO Auto-generated method stub
        return null;
    }
    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }
    @Override
    public User getUser(String userID) {
        // TODO Auto-generated method stub
        return userRepository.findById(userID).orElseThrow(()->new ResoureNotFoundException("User with give id is not found on server !! :"+userID));
    }
    @Override
    public User saveUser(User user) {
        String randomUserId =UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }
    @Override
    public User updateUser(String userID) {
        // TODO Auto-generated method stub
        return null;
    }
}
