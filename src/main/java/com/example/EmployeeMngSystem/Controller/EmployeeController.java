package com.example.EmployeeMngSystem.Controller;

//import com.example.EmployeeMngSystem.Entity.AuthRequest;
import com.example.EmployeeMngSystem.Entity.EmployeeEntity;
import com.example.EmployeeMngSystem.Entity.NewUser;
import com.example.EmployeeMngSystem.Jwt.JwtUtil;
import com.example.EmployeeMngSystem.Service.CustomUserDetailsServiceImpl;
import com.example.EmployeeMngSystem.Service.EmployeeService;
//import com.example.EmployeeMngSystem.Service.UserService;
import com.example.EmployeeMngSystem.Service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private Logger logger = LoggerFactory.getLogger(EmployeeController.class);
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private CustomUserDetailsServiceImpl customUserDetailsService;
    @Autowired
    private UserService userService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
    @PostMapping
    public EmployeeEntity addEmployee(@Valid @RequestBody EmployeeEntity employee) {
        return employeeService.addEmployee(employee);
    }

    @PostMapping("/register")
    public NewUser register(@RequestBody NewUser user) {
        return userService.addNewUser(user);
    }

    @PostMapping("/token")
    public String generateToken(@RequestBody NewUser user) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUserName(),
                        user.getPassword()
                )
        );

        // Only if authentication succeeds
        return jwtUtil.generateToken(user.getUserName());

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
    public List<EmployeeEntity> admin() {
        logger.info("Admin role is set");
        return employeeService.getAllEmployees();

    }

    @GetMapping("/user")
    @PreAuthorize("hasRole('USER')")
    public List<EmployeeEntity> user() {
        logger.info("User role is set");
        return employeeService.getAllEmployees();
    }
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Integer id) {
        employeeService.deleteEmployeeByID(id);
        return "Successfully deleted the employee details: " + id;
    }


}