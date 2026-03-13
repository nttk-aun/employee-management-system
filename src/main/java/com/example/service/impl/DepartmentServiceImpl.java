package com.example.service.impl;

import com.example.service.DepartmentService;
import com.example.demo.dto.DepartmentRequest;
import com.example.demo.dto.DepartmentResponse;
import com.example.demo.entities.Department;
import com.example.demo.entities.Division;
import com.example.demo.exception.DuplicateCodeException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.DivisionRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentRepository departmentRepository;
    private DivisionRepository divisionRepository;

    @Autowired
    public DepartmentServiceImpl(DepartmentRepository departmentRepository, DivisionRepository divisionRepository) {
        this.departmentRepository = departmentRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public DepartmentResponse saveDepartment(DepartmentRequest departmentRequest) {
        try {
            log.info("Saving department: {}", departmentRequest);
            
            // Validate department code is not duplicate
            if (departmentRepository.findByCode(departmentRequest.getCode()).isPresent()) {
                log.error("Department code already exists: {}", departmentRequest.getCode());
                throw new DuplicateCodeException("Department code already exists: " + departmentRequest.getCode());
            }
            
            // Validate division exists
            Division division = divisionRepository.findById(departmentRequest.getDivisionId().intValue()).orElse(null);
            if (division == null) {
                log.error("Division not found with id: {}", departmentRequest.getDivisionId());
                throw new ResourceNotFoundException("Division not found with id: " + departmentRequest.getDivisionId());
            }
            
            // Create new department entity
            Department department = new Department();
            department.setCode(departmentRequest.getCode());
            department.setName(departmentRequest.getName());
            department.setDivision(division);
            
            // Save department
            Department savedDepartment = departmentRepository.save(department);
            log.info("Department saved successfully with id: {}", savedDepartment.getId());
            
            return convertToDepartmentDTO(savedDepartment);
        } catch (RuntimeException e) {
            log.error("Business logic error saving department: {}", e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            log.error("Error saving department: {}", e.getMessage(), e);
            // Check if it's a constraint violation
            if (e.getMessage() != null && e.getMessage().contains("unique constraint")) {
                throw new DuplicateCodeException("Department code already exists: " + departmentRequest.getCode(), e);
            }
            throw new RuntimeException("Error saving department: " + e.getMessage());
        }
    }

    @Override
    public List<DepartmentResponse> findDepartmentGet() {
        try {
            log.info("Finding all departments");
            List<Department> departments = departmentRepository.findAll();
            if (departments == null || departments.isEmpty()) {
                log.warn("No departments found");
                return new ArrayList<>();
            }
            return departments.stream()
                    .map(this::convertToDepartmentDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding all departments: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    @Override
    public DepartmentResponse findDepartmentGetById(Integer departmentId) {
        try {
            log.info("Finding department by id: {}", departmentId);
            Department department = departmentRepository.findById(departmentId).orElse(null);
            if (department == null) {
                log.warn("Department not found with id: {}", departmentId);
                return null;
            }
            return convertToDepartmentDTO(department);
        } catch (Exception e) {
            log.error("Error finding department by id: {}", e.getMessage(), e);
            return null;
        }
    }

    @Override
    public void deleteDepartment(Integer departmentId) {
        try {
            log.info("Deleting department with id: {}", departmentId);
            if (!departmentRepository.existsById(departmentId)) {
                log.warn("Department not found with id: {}", departmentId);
                throw new ResourceNotFoundException("Department not found with id: " + departmentId);
            }
            departmentRepository.deleteById(departmentId);
            log.info("Department deleted successfully with id: {}", departmentId);
        } catch (Exception e) {
            log.error("Error deleting department: {}", e.getMessage(), e);
            throw e;
        }
    }

    private DepartmentResponse convertToDepartmentDTO(Department department) {
        try {
            if (department == null) {
                return null;
            }
            DepartmentResponse departmentResponse = new DepartmentResponse();
            departmentResponse.setId(department.getId());
            departmentResponse.setCode(department.getCode());
            departmentResponse.setName(department.getName());
            if (department.getDivision() != null) {
                departmentResponse.setDivisionId(department.getDivision().getId());
            }
            return departmentResponse;
        } catch (Exception e) {
            log.error("Error converting department to DTO: {}", e.getMessage(), e);
            return null;
        }
    }

}
