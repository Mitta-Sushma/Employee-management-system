package com.sushma.Employee_management_system.service.serviceImp;

import com.sushma.Employee_management_system.dto.auth.LoginRequestDto;
import com.sushma.Employee_management_system.dto.auth.LoginResponseDto;
import com.sushma.Employee_management_system.entity.User;
import com.sushma.Employee_management_system.exception.ResourceNotFoundException;
import com.sushma.Employee_management_system.repository.UserRepository;
import com.sushma.Employee_management_system.service.AuthService;
import com.sushma.Employee_management_system.service.JwtService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImp implements AuthService  {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    @Override
    public LoginResponseDto login(LoginRequestDto requestDto) {
        User user=userRepository.findByUsername(requestDto.getUsername()).orElseThrow(()->new ResourceNotFoundException("User not found"));
        if(!passwordEncoder.matches(requestDto.getPassword(), user.getPassword())){
            throw new ResourceNotFoundException("Invalid username or password");
        }
        String token=jwtService.GenerateToken(user.getUsername(),user.getRole().getRoleName());

        return new LoginResponseDto(token);
    }
}
