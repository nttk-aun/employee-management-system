package com.example.demo.dto;

import lombok.Data;

@Data
public class EmployeeResponse {

    Integer id;

    String code;

    String name;

    String firstName;

    String lastName;

    Integer departmentId;

    Integer divisionId;
}
