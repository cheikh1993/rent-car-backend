package com.example.rentcar.service;

import com.example.rentcar.model.RoleEntity;
import com.example.rentcar.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImp implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImp(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public RoleEntity addRole(RoleEntity role) {
        return roleRepository.save(role);
    }

    @Override
    public List<RoleEntity> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }

    @Override
    public RoleEntity update(RoleEntity id) {
        return null;
    }

    @Override
    public Optional<RoleEntity> findRoleById(Long id) {
        return roleRepository.findById(id);
    }
}
