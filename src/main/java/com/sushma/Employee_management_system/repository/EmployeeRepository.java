package com.sushma.Employee_management_system.repository;

import com.sushma.Employee_management_system.entity.Employee;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee,Long>{
    boolean existsByEmail(@Email(message="Invalid email") @NotBlank(message="Email is required") String email);
    Optional<Employee> findByUserId(Long userId);
    List<Employee> findByManagerId(Long managerId);
}
