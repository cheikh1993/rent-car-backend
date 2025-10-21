package com.example.rentcar.service;

import com.example.rentcar.model.RoleEntity;

import java.util.List;
import java.util.Optional;

public interface RoleService {
    RoleEntity addRole(RoleEntity role);
    List<RoleEntity> getAllRoles();
    void deleteRole(Long id);
    RoleEntity update (RoleEntity id);
    Optional<RoleEntity> findRoleById(Long id);
}
