package com.sushma.Employee_management_system.dto.employee;


import com.sushma.Employee_management_system.entity.Department;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeRequestDto {
    @NotBlank(message="First Name is required")
    private String firstName;
    @NotBlank(message="Last Name is required")
    private String lastName;
    @Email(message="Invalid email")
    @NotBlank(message="Email is required")
    private String email;
    @Pattern(regexp="^[0-9]{10}$",message="Phone number contain exactly 10 digits")
    @NotBlank(message = "Phone Number is required")
    private String phoneNumber;
    @NotNull(message = "Department is required")
    private Long departmentId;
    private Long managerId;
    @NotNull (message="User is required")
    private Long userId;
}
