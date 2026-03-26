package com.corebanking.sukuna.modules.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.corebanking.sukuna.core.util.annotation.ApiMessage;
import com.corebanking.sukuna.core.util.exception.IdInvalidException;
import com.corebanking.sukuna.modules.user.dto.res.ResCreateUserDTO;
import com.corebanking.sukuna.modules.user.dto.res.ResUpdateUserDTO;
import com.corebanking.sukuna.modules.user.entity.User;
import com.corebanking.sukuna.modules.user.service.UserService;

import jakarta.validation.Valid;

@RestController
public class UserController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    // Create a user
    @PostMapping("/users")
    @ApiMessage("Create user")
    public ResponseEntity<ResCreateUserDTO> createUser(@Valid @RequestBody User user)
            throws IdInvalidException {

        boolean isEmailExist = this.userService.isEmailExist(user.getEmail());
        if (isEmailExist) {
            throw new IdInvalidException("Email " + user.getEmail() + " đã tồn tại, vui lòng sử dụng email khác");
        }

        String hashPassword = this.passwordEncoder.encode(user.getPassword());
        user.setPassword(hashPassword);

        User newUser = this.userService.createUser(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.toResCreateUserDTO(newUser));

    }

    // Update a user
    @PutMapping("/users")
    @ApiMessage("Update user")
    public ResponseEntity<ResUpdateUserDTO> updateUser(@RequestBody User user)
            throws IdInvalidException {

        User updatedUser = this.userService.updateUser(user);

        if (updatedUser == null) {
            throw new IdInvalidException("User với id = " + user.getId() + " không tồn tại");
        }

        return ResponseEntity.ok(this.userService.toResUpdateUserDTO(updatedUser));
    }
}
