package com.sushma.Employee_management_system.service;

import com.sushma.Employee_management_system.dto.user.UserRequestDto;
import com.sushma.Employee_management_system.dto.user.UserResponseDto;

public interface UserService {

    UserResponseDto createUser(UserRequestDto requestDto);
}
