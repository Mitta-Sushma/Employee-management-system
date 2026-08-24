package com.sushma.Employee_management_system.exception;

public class EmployeeAccessDeniedException extends RuntimeException {
    public EmployeeAccessDeniedException(String message) {
        super(message);
    }
}
