package com.example.rentcar.controller;

import com.example.rentcar.model.RoleEntity;
import com.example.rentcar.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }


    @PostMapping("/role/add")
    public ResponseEntity<RoleEntity> createUser(@RequestBody RoleEntity user) {
        RoleEntity createUser = roleService.addRole(user);
        return ResponseEntity.ok(createUser);
    }
    @PutMapping("/role")
    public RoleEntity updateRole(@RequestBody RoleEntity role) {
        return roleService.update(role);
    }

    @GetMapping("/roles")
    public  ResponseEntity<List<RoleEntity>> getAllRoles() {

        List<RoleEntity> roles = roleService.getAllRoles();
        return ResponseEntity.ok(roles);
    }

    @DeleteMapping("/role")
    public ResponseEntity<String> deleteRole(@RequestBody RoleEntity role) {
        roleService.deleteRole(role.getId());
        return ResponseEntity.ok( "Delected");
    }

}
