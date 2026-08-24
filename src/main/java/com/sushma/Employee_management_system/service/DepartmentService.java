package com.sushma.Employee_management_system.service;


import com.sushma.Employee_management_system.dto.department.DepartmentRequestDto;
import com.sushma.Employee_management_system.dto.department.DepartmentResponseDto;

import java.util.List;

public interface DepartmentService {
    DepartmentResponseDto createDepartment(DepartmentRequestDto requestDto);

    DepartmentResponseDto getDepartmentById(Long id);

    List<DepartmentResponseDto> getAllDepartments();

    void deleteDepartment(Long id);
}
