package com.example.EmployeeMngSystem.Service;

import com.example.EmployeeMngSystem.Entity.EmployeeEntity;
import com.example.EmployeeMngSystem.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.Arrays.stream;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;
    public EmployeeEntity addEmployee(EmployeeEntity employee) {
        return employeeRepo.save(employee);
    }
    public List<EmployeeEntity> getByNameAndDesignation(String name, String designation) {
        return employeeRepo.findByEmployeeNameAndDesignation(name, designation);
    }

    public EmployeeEntity getEmployeeById(Integer id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }
    public List<EmployeeEntity> getAllEmployees() {
        return employeeRepo.findAll();
    }
    public void deleteEmployeeByID(Integer id) {
        employeeRepo.deleteById(id);
    }
}