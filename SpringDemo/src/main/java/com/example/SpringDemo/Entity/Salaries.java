package com.example.SpringDemo.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "Salaries")
@Data
public class Salaries {

    @Id
    @Column(name = "salary_id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer salary_id;


    @Column(name = "employee_id")
    private Integer employee_id;

    @Column(name = "salary")
    private Double salary;

    @Column(name = "from_date")
    private LocalDate from_date;

    @Column(name = "to_date")
    private LocalDate to_date;



}
