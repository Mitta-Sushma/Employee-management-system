package com.sushma.Employee_management_system.mapper;

import com.sushma.Employee_management_system.dto.department.DepartmentRequestDto;
import com.sushma.Employee_management_system.dto.department.DepartmentResponseDto;
import com.sushma.Employee_management_system.entity.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {
    public Department toEntity(DepartmentRequestDto dto){
        Department department =new Department();
        department.setName(dto.getName());
        department.setDescription(dto.getDescription());
        return department;
    }

    public DepartmentResponseDto toResponseDto(Department department){
        DepartmentResponseDto dto=new DepartmentResponseDto();
        dto.setId(department.getId());
        dto.setName(department.getName());
        dto.setDescription(department.getDescription()) ;
        return dto;
    }
}
