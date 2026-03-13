package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entities.Department;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface DepartmentRepository extends JpaRepository<Department, Integer> {
 
    @Query("SELECT d FROM Department d WHERE d.division.id = :divisionId")
    List<Department> findByDivisionId(@Param("divisionId") Integer divisionId);
    
    Optional<Department> findByCode(String code);
}
