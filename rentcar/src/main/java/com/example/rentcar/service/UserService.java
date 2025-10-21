package com.example.rentcar.service;

import com.example.rentcar.model.UserEntity;

import java.util.List;
import java.util.Optional;

public interface UserService {
    UserEntity addUser(UserEntity user);

    List<UserEntity> findAll();
   Optional<UserEntity> findById(Long id);
    void deleteById(Long id);
    UserEntity findByEmail(String email);
    UserEntity update(UserEntity user);



}
