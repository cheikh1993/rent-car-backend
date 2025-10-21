package com.example.rentcar.service;

import com.example.rentcar.model.RoleEntity;
import com.example.rentcar.model.UserEntity;
import com.example.rentcar.repository.RoleRepository;
import com.example.rentcar.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;

    public UserServiceImp(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserEntity addUser(UserEntity user) {

            return userRepository.save(user);


    }

    @Override
    public List<UserEntity> findAll() {
        return userRepository.findAll();
    }

    @Override
    public Optional<UserEntity> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
            userRepository.deleteById(id);

    }

    @Override
    public UserEntity findByEmail(String email) {
        return null;
    }

    @Override
    public UserEntity update(UserEntity user) {
        return userRepository.save(user);
    }

}
