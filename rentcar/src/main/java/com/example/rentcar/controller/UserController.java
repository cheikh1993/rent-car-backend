package com.example.rentcar.controller;


import com.example.rentcar.model.UserEntity;
import com.example.rentcar.service.RoleService;
import com.example.rentcar.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/add")
    public UserEntity addUser(@RequestBody UserEntity user) {
       return userService.addUser(user);
    }
    @GetMapping
    public ResponseEntity<List<UserEntity>> getAllUsers() {
        List<UserEntity> users = userService.findAll();
        return ResponseEntity.ok(users);
    }

    //One User

    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable Long id) {
        return  userService.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        if (userService.findById(id).isPresent()) {
            userService.deleteById(id);
        }else {
            return ResponseEntity.ok("User not found");
        }
            return ResponseEntity.ok("User deleted successfully");
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<UserEntity> updateUser(@PathVariable Long id, @RequestBody UserEntity user) {
        user.setId(id);
        return ResponseEntity.ok(userService.update(user));
    }

    }

