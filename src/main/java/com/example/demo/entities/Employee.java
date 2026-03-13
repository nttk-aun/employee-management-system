package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;

import com.example.demo.entities.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "AUN_EMPLOYEE")
@Data
@EqualsAndHashCode(callSuper = true)
public class Employee extends BaseEntity {

        @Id
        @SequenceGenerator(
                name = "employeeSeq",
                sequenceName = "AUN_EMPLOYEE_SEQ",
                allocationSize = 1
        )
        @GeneratedValue(
                strategy = GenerationType.SEQUENCE,
                generator = "employeeSeq"
        )
        @Column(name = "ID")
        private Integer id;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "DEPARTMENT_ID")
        private Department department;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "DIVISION_ID")
        private Division division;

        @jakarta.persistence.Transient
        private String firstName;

        @jakarta.persistence.Transient
        private String lastName;

}
