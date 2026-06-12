package com.ijse.aad_75.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long departmentId;
    private String departmentName;
    private String departmentLocation;

    @OneToMany(mappedBy = "department",
            cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<EmployeeDepartment> employeeDepartmentList;
}
