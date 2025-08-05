package com.example.SpringDemo.Repo;

import com.example.SpringDemo.Entity.Employees;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeesRepo extends JpaRepository<Employees,Integer> {

    Employees findByEmployeeId(Integer id);

    @Query("select e from Employees e where firstName  like :value%")
    List<Employees> findAllEmployee(@Param("value") String value);


    @Transactional
    void deleteByEmployeeId(Integer id);

}
