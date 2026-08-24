package com.sushma.Employee_management_system.repository;

import com.sushma.Employee_management_system.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Long>{
}
