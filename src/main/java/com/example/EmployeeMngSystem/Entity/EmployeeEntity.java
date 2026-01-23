package com.example.EmployeeMngSystem.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;
import org.springframework.beans.factory.annotation.Autowired;
import tools.jackson.databind.ser.jdk.JDKKeySerializers;

import java.util.List;

@Entity
public class EmployeeEntity {
    @Id
    @Column(name="employee_id")
    private Integer employeeId;

    @Column(name="employee_name")
    @NotBlank(message = "Employee name must not be blank")
    @Size(min = 3, max = 50, message = "Employee name must be between 3 and 50 characters")
    private String employeeName;

    @NotBlank(message = "Designation must not be blank")
    private String designation;

    @OneToOne(cascade = CascadeType.ALL,  fetch = FetchType.EAGER)
    @JoinColumn(name="address_id")
    private AddressEntity address;
    @ManyToOne(cascade = CascadeType.ALL,  fetch = FetchType.EAGER)
    @JoinColumn(name = "department_id")
    private DepartmentEntity department;
    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinTable(name = "employee_project",
    joinColumns = @JoinColumn(name = "employee_id"),
            inverseJoinColumns = @JoinColumn(name = "project_id")
    )
    private List<ProjectEntity> projects;

    public EmployeeEntity() {

    }

    public EmployeeEntity(Integer employeeId, String employeeName, String designation) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.designation = designation;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
    public AddressEntity getAddress() {
        return address;
    }
    public void setAddress(AddressEntity address) {
        this.address = address;
    }
    public DepartmentEntity getDepartment() {
        return department;
    }
    public void setDepartment(DepartmentEntity department) {
        this.department = department;
    }
    public List<ProjectEntity> getProject() {
        return projects;
    }
    public void setProject(List<ProjectEntity> projects) {
        this.projects = projects;
    }
}
