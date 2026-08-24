package com.sushma.Employee_management_system.controller;

import com.sushma.Employee_management_system.dto.department.DepartmentRequestDto;
import com.sushma.Employee_management_system.dto.department.DepartmentResponseDto;
import com.sushma.Employee_management_system.repository.DepartmentRepository;
import com.sushma.Employee_management_system.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

     @PostMapping("/create")
     public ResponseEntity<DepartmentResponseDto> createDepartment(@Valid @RequestBody DepartmentRequestDto dto){
         DepartmentResponseDto response=departmentService.createDepartment(dto);
         return ResponseEntity.status(HttpStatus.CREATED).body(response);
     }

     @GetMapping("/getByID/{id}")
     public ResponseEntity<DepartmentResponseDto> getById(@PathVariable Long id){
         DepartmentResponseDto responseDto =departmentService.getDepartmentById(id);
         return ResponseEntity.status(HttpStatus.OK).body(responseDto);
     }

     @GetMapping("/getAll")
     public ResponseEntity<List<DepartmentResponseDto>> getAllDepartments(){
         List<DepartmentResponseDto> responseDtos =departmentService.getAllDepartments();
         return ResponseEntity.status(HttpStatus.OK).body(responseDtos);
     }

     @DeleteMapping("/delete/{id}")
     public ResponseEntity<?> delete(@PathVariable Long id){
         departmentService.deleteDepartment(id);
         return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
     }
}
