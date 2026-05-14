package com.example.Test.repository;

import com.example.Test.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Employee findByName(String name);

    // SEARCH
    List<Employee> findByNameContainingIgnoreCase(String keyword);

}