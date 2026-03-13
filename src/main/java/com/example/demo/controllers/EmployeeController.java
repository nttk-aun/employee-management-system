package com.example.demo.controllers;
import java.util.List;
import java.util.ArrayList;

import com.example.demo.dto.EmployeeRequest;
import com.example.demo.dto.EmployeeResponse;
import com.example.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;




@RestController
@RequestMapping("/api/employees")
@Slf4j
public class EmployeeController {

    private EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @GetMapping("/get")
    public List<EmployeeResponse> findEmployeeGet() {
        try {
            log.info("Finding all employees");
            return employeeService.findEmployeeGet();
        } catch (Exception e) {
            log.error("Error finding employees: {}", e.getMessage());
            return new ArrayList<>();
        }
    }

    @GetMapping("/get/by-emp-code")
    public EmployeeResponse findEmployeeGetByEmpCode(@RequestParam String empCode) {
        try {
            log.info("Finding employee by empCode: {}", empCode);
            return employeeService.findEmployeeGetByEmpCode(empCode);
        } catch (Exception e) {
            log.error("Error finding employee by empCode: {}", e.getMessage());
            return null;
        }
    }

    @PostMapping("/save")
    public EmployeeResponse saveEmployee(@RequestBody @Valid EmployeeRequest employeeRequest) {
        try {
            log.info("Saving employee: {}", employeeRequest);
            return employeeService.saveEmployee(employeeRequest);
        } catch (Exception e) {
            log.error("Error saving employee: {}", e.getMessage(), e);
            throw e;
        }
    }

    @DeleteMapping("/delete")
    public void deleteEmployee(@RequestParam Integer employeeId) {
        try {
            log.info("Deleting employee with id: {}", employeeId);
            employeeService.deleteEmployee(employeeId);
        } catch (Exception e) {
            log.error("Error deleting employee: {}", e.getMessage(), e);
            throw e;
        }
    }


    
}