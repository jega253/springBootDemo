package com.example.SpringDemo.Entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Table(name = "Employees")
@Entity
@Data
public class Employees {

    @Id
    @Column(name = "employee_id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer employeeId;

    @Column(name = "first_name")
    private String firstName;


    @Column(name = "last_name")
    private  String lastName;

//    @Column(name = "department_id")
//    private Integer departmentId;

    @Column(name = "hire_date")
    private LocalDate hireDate;

    @Column(name = "job_title")
    private String jobTitle;

    @Column(name = "password")
    private String password;

    @Column(name = "email")
    private String email;


    @OneToMany(cascade = CascadeType.REMOVE)
    @JoinColumn(name = "employee_id")
    private List<Salaries> salaries = new ArrayList<>();

    @OneToMany(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "department_id")
    private List<Departments> departments;



}
