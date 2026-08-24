package com.sushma.Employee_management_system.entity;

import com.sushma.Employee_management_system.enums.AttendanceStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name="attendances")
public class Attendance {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    @Enumerated (EnumType.STRING)
    private AttendanceStatus status;
    @ManyToOne
    @JoinColumn (name="employee_id")
    private Employee employee;
}
