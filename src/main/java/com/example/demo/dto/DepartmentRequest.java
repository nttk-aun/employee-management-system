package com.example.demo.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DepartmentRequest {

    @NotEmpty
    String code;

    @NotEmpty
    String name;

    @NotNull
    Long divisionId;

}
