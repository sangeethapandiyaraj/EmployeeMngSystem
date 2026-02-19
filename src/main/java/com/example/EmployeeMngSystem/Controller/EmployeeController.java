package com.example.EmployeeMngSystem.Controller;

import com.example.EmployeeMngSystem.Entity.EmployeeEntity;
import com.example.EmployeeMngSystem.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/employees/ui")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // 1️⃣ View All Employees
    @GetMapping
    public String viewEmployees(Model model) {
        List<EmployeeEntity> employees = employeeService.getAllEmployees();
        model.addAttribute("employees", employees);
        return "employee-list";
    }

    // 2️⃣ Show Add Form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new EmployeeEntity());
        return "employee-form";
    }

    // 3️⃣ Save Employee (Create + Update)
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute EmployeeEntity employee) {
        employeeService.addEmployee(employee);
        return "redirect:/employees/ui";
    }

    // 4️⃣ Edit Employee
    @GetMapping("/edit/{id}")
    public String editEmployee(@PathVariable Integer id, Model model) {
        EmployeeEntity employee = employeeService.getEmployeeById(id);
        model.addAttribute("employee", employee);
        return "employee-form";
    }

    // 5️⃣ Delete Employee
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Integer id) {
        employeeService.deleteEmployeeByID(id);
        return "redirect:/employees/ui";
    }
}
