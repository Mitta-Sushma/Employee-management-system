package com.sushma.Employee_management_system.service;

import com.sushma.Employee_management_system.dto.employee.EmployeeRequestDto;
import com.sushma.Employee_management_system.dto.employee.EmployeeResponseDto;

import java.nio.file.AccessDeniedException;
import java.util.List;

public interface EmployeeService {
    EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto);
    EmployeeResponseDto getEmployeeById(Long id);
    List<EmployeeResponseDto> getAllEmployees();
    void deleteEmployee(Long id);

    EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto);
}
