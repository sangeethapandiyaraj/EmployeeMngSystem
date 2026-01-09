package com.example.EmployeeMngSystem.Service;

import com.example.EmployeeMngSystem.Entity.EmployeeEntity;
import com.example.EmployeeMngSystem.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;
public EmployeeEntity addEmployee(EmployeeEntity employee) {
    return employeeRepo.save(employee);
}

    public EmployeeEntity getEmployeeById(Integer id) {
        return employeeRepo.getById(id);
}

}
