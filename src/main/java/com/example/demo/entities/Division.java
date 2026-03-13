package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import jakarta.persistence.FetchType;
import java.util.List;
import jakarta.persistence.CascadeType;
import com.example.demo.entities.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "AUN_DIVISION")
@Data
@EqualsAndHashCode(callSuper = true)
public class Division extends BaseEntity {

        @Id
        @SequenceGenerator(
                name = "divisionSeq",
                sequenceName = "AUN_DIVISION_SEQ",
                allocationSize = 1
        )
        @GeneratedValue(
                strategy = GenerationType.SEQUENCE,
                generator = "divisionSeq"
        )
        @Column(name = "ID")
        private Integer id;

        @OneToMany(mappedBy = "division", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
        private List<Department> departments;





    
}
