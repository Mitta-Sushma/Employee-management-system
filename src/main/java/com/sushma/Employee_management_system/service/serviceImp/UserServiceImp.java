package com.sushma.Employee_management_system.service.serviceImp;

import com.sushma.Employee_management_system.dto.user.UserRequestDto;
import com.sushma.Employee_management_system.dto.user.UserResponseDto;
import com.sushma.Employee_management_system.entity.Role;
import com.sushma.Employee_management_system.entity.User;
import com.sushma.Employee_management_system.exception.ResourceNotFoundException;
import com.sushma.Employee_management_system.mapper.UserMapper;
import com.sushma.Employee_management_system.repository.RoleRepository;
import com.sushma.Employee_management_system.repository.UserRepository;
import com.sushma.Employee_management_system.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDto createUser(UserRequestDto requestDto) {
        Role role=roleRepository.findById(requestDto.getRoleId()).orElseThrow(()->new ResourceNotFoundException("Role not found"));
        User user=userMapper.toEntity(requestDto);
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        user.setRole(role);
        User save=userRepository.save(user);
        UserResponseDto response=userMapper.responseDto(save);
        return response;
    }
}
