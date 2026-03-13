package com.example.demo.controllers;

import java.util.List;
import java.util.ArrayList;

import com.example.demo.dto.DepartmentRequest;
import com.example.demo.dto.DepartmentResponse;
import com.example.service.DepartmentService;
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
@RequestMapping("/api/departments")
@Slf4j
public class DepartmentController {

    private DepartmentService departmentService;

    @Autowired
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/get")
    public List<DepartmentResponse> findDepartmentGet() {
        try {
            log.info("Finding all departments");
            return departmentService.findDepartmentGet();
        } catch (Exception e) {
            log.error("Error finding all departments: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    @GetMapping("/get/by-department-id")
    public DepartmentResponse findDepartmentGetById(@RequestParam Integer departmentId) {
        try {
            log.info("Finding department by departmentId: {}", departmentId);
            return departmentService.findDepartmentGetById(departmentId);
        } catch (Exception e) {
            log.error("Error finding department by departmentId: {}", e.getMessage(), e);
            return null;
        }
    }

    @PostMapping("/save")
    public DepartmentResponse saveDepartment(@RequestBody @Valid DepartmentRequest departmentRequest) {
        try {
            log.info("Saving department: {}", departmentRequest);
            return departmentService.saveDepartment(departmentRequest);
        } catch (Exception e) {
            log.error("Error saving department: {}", e.getMessage(), e);
            throw e;
        }
    }

    @DeleteMapping("/delete")
    public void deleteDepartment(@RequestParam Integer departmentId) {
        try {
            log.info("Deleting department with id: {}", departmentId);
            departmentService.deleteDepartment(departmentId);
        } catch (Exception e) {
            log.error("Error deleting department: {}", e.getMessage(), e);
            throw e;
        }
    }

}
