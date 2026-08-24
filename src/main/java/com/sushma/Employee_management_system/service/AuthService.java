package com.sushma.Employee_management_system.service;

import com.sushma.Employee_management_system.dto.auth.LoginRequestDto;
import com.sushma.Employee_management_system.dto.auth.LoginResponseDto;

public interface AuthService {

    LoginResponseDto login (LoginRequestDto requestDto);
}
