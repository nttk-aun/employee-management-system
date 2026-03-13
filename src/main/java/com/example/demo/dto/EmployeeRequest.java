package com.example.demo.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class EmployeeRequest {

    @NotEmpty
    String empCode;

    @NotEmpty
    String firstName;

    @NotEmpty
    String lastName;

    Long departmentId;

    Long divisionId;
}
