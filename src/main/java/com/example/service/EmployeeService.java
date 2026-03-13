package com.example.service;

import java.util.List;

import com.example.demo.dto.EmployeeRequest;
import com.example.demo.dto.EmployeeResponse;

public interface EmployeeService {
    
    List<EmployeeResponse> findEmployeeGet();
    EmployeeResponse findEmployeeGetByEmpCode(String empCode);
    EmployeeResponse saveEmployee(EmployeeRequest employee);
    void deleteEmployee(Integer employeeId);
   
}
