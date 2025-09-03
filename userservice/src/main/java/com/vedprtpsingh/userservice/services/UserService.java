package com.vedprtpsingh.userservice.services;
import java.util.List;

import org.springframework.stereotype.Service;

import com.vedprtpsingh.userservice.entities.User;
@Service
public interface UserService {
    //create
    User saveUser(User usber);
    //get all user
    List<User>getAllUser();
    //get single user of giver userID
    User getUser(String userID);
    User deleteUser(String userID);
    User updateUser(String userID);
}
