package com.sushma.Employee_management_system.mapper;

import com.sushma.Employee_management_system.dto.employee.EmployeeRequestDto;
import com.sushma.Employee_management_system.dto.employee.EmployeeResponseDto;
import com.sushma.Employee_management_system.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {
    public Employee toEntity(EmployeeRequestDto dto){
        Employee employee=new Employee();
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setPhoneNumber(dto.getPhoneNumber());
        return employee;
    }

    public EmployeeResponseDto toResponseDto(Employee employee){
        EmployeeResponseDto employeeResponseDto=new EmployeeResponseDto();
        employeeResponseDto.setId(employee.getId());
        employeeResponseDto.setFirstName(employee.getFirstName());
        employeeResponseDto.setLastName(employee.getLastName());
        employeeResponseDto.setEmail(employee.getEmail());
        employeeResponseDto.setPhoneNumber(employee.getPhoneNumber());

        if(employee.getDepartment()!=null){
            employeeResponseDto.setDepartmentName(employee.getDepartment().getName());
        }
        if(employee.getManager()!=null){
            employeeResponseDto.setManagerName(employee.getManager().getFirstName()+" "+employee.getManager().getLastName());
        }
        if(employee.getUser() !=null){
            employeeResponseDto.setUserId(employee.getUser().getId());
        }

        return employeeResponseDto;

    }
}
