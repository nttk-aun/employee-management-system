package com.example.demo.controllers;
import java.util.List;
import java.util.ArrayList;

import com.example.service.DivisionService;
import com.example.demo.dto.DivisionResponse;
import com.example.demo.dto.DepartmentResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;




@RestController
@RequestMapping("/api/divisions")
@Slf4j  
public class DivisionController {

    private DivisionService divisionService;

    @Autowired
    public DivisionController(DivisionService divisionService){
        this.divisionService = divisionService;
    }

    // @GetMapping("/get")
    // public List<DivisionResponse> findDivisionGet() {
    //     try {
    //         log.info("Finding all employees");
    //         return divisionService.findDivisionGetById(divisionId);
    //     } catch (Exception e) {
    //         log.error("Error finding employees: {}", e.getMessage());
    //         return new ArrayList<>();
    //     }
    // }

    @GetMapping("/get/by-division-id")
    public DivisionResponse findDivisionGetById(@RequestParam Integer divisionId) {
        try {
            log.info("Finding division by divisionId: {}", divisionId);
            return divisionService.findDivisionGetById(divisionId);
        } catch (Exception e) {
            log.error("Error finding division by divisionId: {}", e.getMessage(), e);
            return null;
        }
    }

    @GetMapping("/get/departments/by-division-id")
    public List<DepartmentResponse> findDepartmentsByDivisionId(@RequestParam Integer divisionId) {
        try {
            log.info("Finding departments by divisionId: {}", divisionId);
            return divisionService.findDepartmentsByDivisionId(divisionId);
        } catch (Exception e) {
            log.error("Error finding departments by divisionId: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    // @PostMapping("/save")
    // public List<DivisionResponse> saveDivision(@RequestBody @Valid DivisionRequest division) {
    //     try {
    //         log.info("save Employee : {} ",employee);
    //     return divisionService.saveDivision(division);
    //     } catch (Exception e) {
    //         log.error("Error saving division: {}", e.getMessage());
    //     return new ArrayList<>();
    //     }
        
    // }


    // @DeleteMapping("/delete")
    // public void deleteEmployee(@RequestBody @Valid EmployeeRequest employee) {
    //     try {
    //         log.info("delete Employee : {} ",employee);
    //         employeeService.deleteEmployee(employee);
    //     } catch (Exception e) {
    //         log.error("Error deleting employee: {}", e.getMessage());
    //     }
    // }


    
}