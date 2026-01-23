package com.example.EmployeeMngSystem.Controller;

import com.example.EmployeeMngSystem.Entity.EmployeeEntity;
import com.example.EmployeeMngSystem.Service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @PostMapping
    public EmployeeEntity addEmployee(@Valid @RequestBody EmployeeEntity employee) {
        return employeeService.addEmployee(employee);
    }

    @GetMapping("/{id}")
    public EmployeeEntity getEmployee(@PathVariable Integer id) {
        return employeeService.getEmployeeById(id);
    }
    @GetMapping
    public List<EmployeeEntity> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    @GetMapping("/search")
    public List<EmployeeEntity> searchEmployee(@RequestParam String name, @RequestParam String designation) {
        return employeeService.getByNameAndDesignation(name, designation);
    }
    @GetMapping("/check")
    public String checkEmployee(@RequestParam String name, @RequestParam String designation) {
        return "Verified the employee details";
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String admin() {
        return "Admin level access";
    }

    @GetMapping("/user")
    @PreAuthorize("hasRole('USER')")
    public String user() {
        return "User level access";
    }
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Integer id) {
        employeeService.deleteEmployeeByID(id);
        return "Successfully deleted employee with id: " + id;
    }

}