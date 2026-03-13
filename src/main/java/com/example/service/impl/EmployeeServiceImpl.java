package com.example.service.impl;

import com.example.demo.dto.EmployeeRequest;
import com.example.demo.dto.EmployeeResponse;
import com.example.demo.entities.Employee;
import com.example.demo.entities.Department;
import com.example.demo.entities.Division;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.DivisionRepository;
import com.example.service.EmployeeService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;
    private DepartmentRepository departmentRepository;
    private DivisionRepository divisionRepository;

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepository, 
                              DepartmentRepository departmentRepository,
                              DivisionRepository divisionRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public List<EmployeeResponse> findEmployeeGet() {
        try {
            log.info("Finding all employees");
            List<Employee> employees = employeeRepository.findAll();
            if (employees == null || employees.isEmpty()) {
                log.warn("No employees found");
                return new ArrayList<>();
            }
            return employees.stream()
                    .map(this::convertToEmployeeDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error finding all employees: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    @Override
    public EmployeeResponse findEmployeeGetByEmpCode(String empCode) {
        try {
            log.info("Finding employee by empCode: {}", empCode);
            Employee employee = employeeRepository.findByCode(empCode).orElse(null);
            if (employee == null) {
                log.warn("Employee not found with empCode: {}", empCode);
                return null;
            }
            return convertToEmployeeDTO(employee);
        } catch (Exception e) {
            log.error("Error finding employee by empCode: {}", e.getMessage(), e);
            return null;
        }
    }

    @Override
    public EmployeeResponse saveEmployee(EmployeeRequest employeeRequest) {
        try {
            log.info("Saving employee: {}", employeeRequest);
            
            // Validate employee code is not duplicate
            if (employeeRepository.findByCode(employeeRequest.getEmpCode()).isPresent()) {
                log.error("Employee code already exists: {}", employeeRequest.getEmpCode());
                throw new com.example.demo.exception.DuplicateCodeException("Employee code already exists: " + employeeRequest.getEmpCode());
            }
            
            // Create new employee entity
            Employee employee = new Employee();
            employee.setCode(employeeRequest.getEmpCode());
            employee.setFirstName(employeeRequest.getFirstName());
            employee.setLastName(employeeRequest.getLastName());
            
            // Set name from firstName + lastName
            String fullName = employeeRequest.getFirstName() + " " + employeeRequest.getLastName();
            employee.setName(fullName);
            
            // Handle departmentId - set to null if not found
            if (employeeRequest.getDepartmentId() != null) {
                Department department = departmentRepository.findById(employeeRequest.getDepartmentId().intValue()).orElse(null);
                if (department != null) {
                    employee.setDepartment(department);
                    log.info("Department found and set: {}", department.getId());
                } else {
                    employee.setDepartment(null);
                    log.warn("Department not found with id: {}, setting to null", employeeRequest.getDepartmentId());
                }
            } else {
                employee.setDepartment(null);
                log.info("DepartmentId not provided, setting to null");
            }
            
            // Handle divisionId - set to null if not found
            if (employeeRequest.getDivisionId() != null) {
                Division division = divisionRepository.findById(employeeRequest.getDivisionId().intValue()).orElse(null);
                if (division != null) {
                    employee.setDivision(division);
                    log.info("Division found and set: {}", division.getId());
                } else {
                    employee.setDivision(null);
                    log.warn("Division not found with id: {}, setting to null", employeeRequest.getDivisionId());
                }
            } else {
                employee.setDivision(null);
                log.info("DivisionId not provided, setting to null");
            }
            
            // Save employee
            Employee savedEmployee = employeeRepository.save(employee);
            log.info("Employee saved successfully with id: {}", savedEmployee.getId());
            
            return convertToEmployeeDTO(savedEmployee);
        } catch (Exception e) {
            log.error("Error saving employee: {}", e.getMessage(), e);
            throw new RuntimeException("Error saving employee: " + e.getMessage());
        }
    }

    @Override
    public void deleteEmployee(Integer employeeId) {
        try {
            log.info("Deleting employee with id: {}", employeeId);
            if (!employeeRepository.existsById(employeeId)) {
                log.warn("Employee not found with id: {}", employeeId);
                throw new RuntimeException("Employee not found with id: " + employeeId);
            }
            employeeRepository.deleteById(employeeId);
            log.info("Employee deleted successfully with id: {}", employeeId);
        } catch (Exception e) {
            log.error("Error deleting employee: {}", e.getMessage(), e);
            throw e;
        }
    }

    private EmployeeResponse convertToEmployeeDTO(Employee employee) {
        try {
            if (employee == null) {
                return null;
            }
            EmployeeResponse response = new EmployeeResponse();
            response.setId(employee.getId());
            response.setCode(employee.getCode());
            response.setName(employee.getName());
            
            // Parse firstName and lastName from name field
            // Since firstName and lastName are @Transient, we need to parse from name
            if (employee.getName() != null && !employee.getName().isEmpty()) {
                String[] nameParts = employee.getName().split(" ", 2);
                if (nameParts.length > 0) {
                    response.setFirstName(nameParts[0]);
                } else {
                    response.setFirstName("");
                }
                if (nameParts.length > 1) {
                    response.setLastName(nameParts[1]);
                } else {
                    response.setLastName("");
                }
            } else {
                // If name is null, try to use transient fields if available
                response.setFirstName(employee.getFirstName() != null ? employee.getFirstName() : "");
                response.setLastName(employee.getLastName() != null ? employee.getLastName() : "");
            }
            
            if (employee.getDepartment() != null) {
                response.setDepartmentId(employee.getDepartment().getId());
            } else {
                response.setDepartmentId(null);
            }
            
            if (employee.getDivision() != null) {
                response.setDivisionId(employee.getDivision().getId());
            } else {
                response.setDivisionId(null);
            }
            
            return response;
        } catch (Exception e) {
            log.error("Error converting employee to DTO: {}", e.getMessage(), e);
            return null;
        }
    }

}
