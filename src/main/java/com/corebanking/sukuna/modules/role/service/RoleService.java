package com.corebanking.sukuna.modules.role.service;

import org.springframework.stereotype.Service;

import com.corebanking.sukuna.modules.role.entity.Role;
import com.corebanking.sukuna.modules.role.repository.RoleRepository;

@Service
public class RoleService {
    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role create(Role r) {
        return this.roleRepository.save(r);
    }

}
