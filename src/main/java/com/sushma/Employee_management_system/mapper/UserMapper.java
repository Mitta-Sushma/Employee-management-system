package com.sushma.Employee_management_system.mapper;


import com.sushma.Employee_management_system.dto.user.UserRequestDto;
import com.sushma.Employee_management_system.dto.user.UserResponseDto;
import com.sushma.Employee_management_system.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserRequestDto dto){
        User user=new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        return user;
    }

    public UserResponseDto responseDto(User user){
        UserResponseDto responseDto=new UserResponseDto();
        responseDto.setId(user.getId());
        responseDto.setUsername(user.getUsername());
        responseDto.setRoleName(user.getRole().getRoleName());
        return responseDto;
    }
}
