package com.sushma.Employee_management_system.entity;


import com.sushma.Employee_management_system.enums.LeaveStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name="leaves")
public class Leave {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    @Enumerated(EnumType.STRING)
    private LeaveStatus status;
    private LocalDate appliedDate;

    @ManyToOne
    @JoinColumn (name="employee_id")
    private Employee employee;

}
