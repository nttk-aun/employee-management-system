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
import jakarta.persistence.UniqueConstraint;

import com.example.demo.entities.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "AUN_DEPARTMENT", uniqueConstraints = {
    @UniqueConstraint(name = "UK_DEPARTMENT_CODE", columnNames = "code")
})
@Data
@EqualsAndHashCode(callSuper = true)
public class Department extends BaseEntity {

        @Id
        @SequenceGenerator(
                name = "departmentSeq",
                sequenceName = "AUN_DEPARTMENT_SEQ",
                allocationSize = 1
        )
        @GeneratedValue(
                strategy = GenerationType.SEQUENCE,
                generator = "departmentSeq"
        )
        @Column(name = "ID")
        private Integer id;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "DIVISION_ID")
        private Division division;

        

    
}
