package com.sushma.Employee_management_system.repository;

import com.sushma.Employee_management_system.entity.User;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long>{
   Optional<User> findByUsername(@NotBlank(message="Username is required") String username);
}
