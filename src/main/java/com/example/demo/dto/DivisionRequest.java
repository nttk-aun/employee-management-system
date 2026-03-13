package com.example.demo.dto;

import lombok.Data;
import jakarta.validation.constraints.NotEmpty;

@Data
public class DivisionRequest {


    Integer id;
    
    @NotEmpty
    String name;

    @NotEmpty
    String code;

}
