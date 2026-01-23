package com.example.EmployeeMngSystem.Repository;

import com.example.EmployeeMngSystem.Entity.DepartmentEntity;
import com.example.EmployeeMngSystem.Entity.EmployeeEntity;
import com.example.EmployeeMngSystem.Entity.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<EmployeeEntity,Integer> {
    List<EmployeeEntity> findByEmployeeNameAndDesignation(String employeeName, String designation);
}