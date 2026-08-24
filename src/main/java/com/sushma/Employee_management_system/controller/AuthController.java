package com.sushma.Employee_management_system.controller;


import com.sushma.Employee_management_system.dto.auth.LoginRequestDto;
import com.sushma.Employee_management_system.dto.auth.LoginResponseDto;
import com.sushma.Employee_management_system.service.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto dto){
        LoginResponseDto responseDto =authService.login(dto);
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }
}
