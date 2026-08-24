package com.sushma.Employee_management_system.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="employees")
public class Employee {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    @Column(nullable = false,unique = true)
    private String email;
    private String phoneNumber;
    private LocalDate joiningDate;

    @OneToOne
    @JoinColumn(name="user_id")
    private User user;

    @ManyToOne
    @JoinColumn (name="department_id")
    private Department department;

    @ManyToOne
    @JoinColumn (name="manager_id")
    private Employee manager;

    @OneToMany(mappedBy = "manager")
    private List<Employee> teamMembers;

    @OneToMany (mappedBy = "employee")
    private List<Leave> leaves;

    @OneToMany(mappedBy = "employee")
    private List<Attendance> attendances;
}
