package com.corebanking.sukuna.modules.role.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.corebanking.sukuna.core.util.annotation.ApiMessage;
import com.corebanking.sukuna.core.util.exception.IdInvalidException;
import com.corebanking.sukuna.modules.role.entity.Role;
import com.corebanking.sukuna.modules.role.service.RoleService;

import jakarta.validation.Valid;

@RestController
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping("/roles")
    @ApiMessage("Create a role")
    public ResponseEntity<Role> create(@Valid @RequestBody Role r) throws IdInvalidException {
        return ResponseEntity.ok(this.roleService.create(r));
    }
}
