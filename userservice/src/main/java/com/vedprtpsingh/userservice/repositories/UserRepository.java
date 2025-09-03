package com.vedprtpsingh.userservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vedprtpsingh.userservice.entities.User;

public interface UserRepository extends JpaRepository<User,String>{

}
