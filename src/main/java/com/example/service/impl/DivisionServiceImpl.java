package com.example.service.impl;


import com.example.service.DivisionService;
import com.example.demo.dto.DivisionResponse;
import com.example.demo.dto.DepartmentResponse;
import com.example.demo.entities.Division;
import com.example.demo.entities.Department;
import com.example.demo.repository.DivisionRepository;
import com.example.demo.repository.DepartmentRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DivisionServiceImpl implements DivisionService {


    private DivisionRepository divisionRepository;
    private DepartmentRepository departmentRepository;

    @Autowired
    public DivisionServiceImpl(DivisionRepository divisionRepository, DepartmentRepository departmentRepository) {
        this.divisionRepository = divisionRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public DivisionResponse findDivisionGetById(Integer divisionId) {
        try {
            log.info("Finding division by id: {}", divisionId);
            Division division = divisionRepository.findById(divisionId).orElse(null);
            if (division == null) {
                log.warn("Division not found with id: {}", divisionId);
                return null;
            }
            return convertToDivisionDTO(division);
        } catch (Exception e) {
            log.error("Error finding division by id: {}", e.getMessage(), e);
            return null;
        }
    }

    @Override
    public List<DepartmentResponse> findDepartmentsByDivisionId(Integer divisionId) {
        try {
            log.info("Finding departments by division id: {}", divisionId);
            List<Department> departments = departmentRepository.findByDivisionId(divisionId);
            if (departments == null || departments.isEmpty()) {
                log.warn("No departments found for division id: {}", divisionId);
                return new ArrayList<>();
            }
            return departments.stream()
                    .map(this::convertToDepartmentDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding departments by division id: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    private DivisionResponse convertToDivisionDTO(Division division) {
        try {
            if (division == null) {
                return null;
            }
            DivisionResponse divisionResponse = new DivisionResponse();
            divisionResponse.setId(division.getId());
            divisionResponse.setCode(division.getCode());
            divisionResponse.setName(division.getName());
            return divisionResponse;
        } catch (Exception e) {
            log.error("Error converting division to DTO: {}", e.getMessage(), e);
            return null;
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
