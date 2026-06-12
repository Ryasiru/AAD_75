package com.ijse.aad_75.entity;

import com.ijse.aad_75.enumaration.EmployeeStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long employeeId;
    private String firstName;
    private String lastName;
    private String address;
    private LocalDateTime joinedDate;
    @Enumerated(EnumType.STRING)
    private EmployeeStatus employeeStatus;

    @OneToMany(mappedBy = "employee",
            cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<EmployeeDepartment> employeeDepartmentList;
}
