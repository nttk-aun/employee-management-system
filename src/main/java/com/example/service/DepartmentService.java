package com.example.service;

import com.example.demo.dto.DepartmentRequest;
import com.example.demo.dto.DepartmentResponse;
import java.util.List;

public interface DepartmentService {
    
    DepartmentResponse saveDepartment(DepartmentRequest departmentRequest);
    List<DepartmentResponse> findDepartmentGet();
    DepartmentResponse findDepartmentGetById(Integer departmentId);
    void deleteDepartment(Integer departmentId);
    
}
