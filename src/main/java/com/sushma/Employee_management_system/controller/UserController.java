package com.sushma.Employee_management_system.controller;

import com.sushma.Employee_management_system.dto.user.UserRequestDto;
import com.sushma.Employee_management_system.dto.user.UserResponseDto;
import com.sushma.Employee_management_system.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserResponseDto> createUser(@RequestBody UserRequestDto requestDto){
        UserResponseDto response= userService.createUser(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
