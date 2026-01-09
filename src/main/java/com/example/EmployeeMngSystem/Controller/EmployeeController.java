package com.example.EmployeeMngSystem.Controller;

import com.example.EmployeeMngSystem.Entity.EmployeeEntity;
import com.example.EmployeeMngSystem.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @PostMapping
    public EmployeeEntity addEmployee(@RequestBody EmployeeEntity employee) {
        return employeeService.addEmployee(employee);
    }

    @GetMapping("/{id}")
    public EmployeeEntity getEmployee(@PathVariable Integer id) {
        return employeeService.getEmployeeById(id);
    }
}
