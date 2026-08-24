package com.sushma.Employee_management_system.service.serviceImp;

import com.sushma.Employee_management_system.dto.department.DepartmentRequestDto;
import com.sushma.Employee_management_system.dto.department.DepartmentResponseDto;
import com.sushma.Employee_management_system.entity.Department;
import com.sushma.Employee_management_system.exception.DepartmentHasEmployeeException;
import com.sushma.Employee_management_system.exception.ResourceNotFoundException;
import com.sushma.Employee_management_system.mapper.DepartmentMapper;
import com.sushma.Employee_management_system.repository.DepartmentRepository;
import com.sushma.Employee_management_system.service.DepartmentService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DepartmentServiceImp implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto requestDto) {
        Department department = departmentMapper.toEntity(requestDto);
        Department saveDepartment=departmentRepository.save(department);
        DepartmentResponseDto responseDto = departmentMapper.toResponseDto(saveDepartment);
        return responseDto;
    }

    @Override
    public DepartmentResponseDto getDepartmentById(Long id) {
        Department getDepartment=departmentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Department Not Found"));
        DepartmentResponseDto responseDto =departmentMapper.toResponseDto(getDepartment);
        return responseDto;
    }

    @Override
    public List<DepartmentResponseDto> getAllDepartments() {
        List<Department> getAll=departmentRepository.findAll();
        List<DepartmentResponseDto> response=getAll.stream().map(department->departmentMapper.toResponseDto(department)).toList();
        return response;
    }

    @Override
    public void deleteDepartment(Long id) {
        Department department=departmentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("The Department you wanted to delete is Not Found"));
        if(!department.getEmployees().isEmpty()){
            throw new DepartmentHasEmployeeException("Cannot delete department because employees are assigned to it") ;
        }
        departmentRepository.delete(department);
    }
}
