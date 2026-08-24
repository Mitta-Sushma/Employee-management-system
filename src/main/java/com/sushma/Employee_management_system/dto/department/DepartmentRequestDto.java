package com.sushma.Employee_management_system.dto.department;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DepartmentRequestDto {
    @NotBlank(message="Department name is required")
    private String name;
    private String description;

}
