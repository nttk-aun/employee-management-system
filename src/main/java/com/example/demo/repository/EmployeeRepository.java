package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entities.Employee;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    
    Optional<Employee> findByCode(String code);
}
