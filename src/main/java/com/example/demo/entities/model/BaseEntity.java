package com.example.demo.entities.model;

import java.io.Serializable;

import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import lombok.Data;

@Data
@MappedSuperclass
public class BaseEntity implements Serializable{
    
    private String code;
    private String name;
    
    @Version
    private Long version;

}
