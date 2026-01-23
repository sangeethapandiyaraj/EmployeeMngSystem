package com.example.EmployeeMngSystem;

import com.example.EmployeeMngSystem.Entity.AddressEntity;
import com.example.EmployeeMngSystem.Entity.DepartmentEntity;
import com.example.EmployeeMngSystem.Entity.EmployeeEntity;
import com.example.EmployeeMngSystem.Entity.ProjectEntity;
import com.example.EmployeeMngSystem.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class EmployeeMngSystemApplication implements CommandLineRunner {
    @Autowired
    private EmployeeRepo employeeRepo;

    public static void main(String[] args) {
        SpringApplication.run(EmployeeMngSystemApplication.class, args);

    }

        @Override
        public void run (String[] args) throws Exception {
            DepartmentEntity department = new DepartmentEntity("CSE", "CS001");
            EmployeeEntity employee1 = new EmployeeEntity(1001, "Sangeetha", "Java Developer");
            EmployeeEntity employee2 = new EmployeeEntity(1002, "Rajesh", "Python Developer");
            List<EmployeeEntity> employees = Arrays.asList(employee1, employee2);
            ProjectEntity project1 = new ProjectEntity("BOA", "BOA001");
            ProjectEntity project2 = new ProjectEntity("SCB", "SCB002");

            List<ProjectEntity> projects = Arrays.asList(project1, project2);

//            AddressEntity address1 = new AddressEntity("nmk colony","trichy", "tamilnadu", "india");
//            AddressEntity address2 = new AddressEntity("kk nagar","chennai","tamilnadu","india");
//            List<AddressEntity> addresses = Arrays.asList(address1, address2);

            for(EmployeeEntity employee : employees) {
                employee.setDepartment(department);
                employee1.setAddress(new AddressEntity("nmk colony","trichy","tamilnadu","india"));
                employee2.setAddress(new AddressEntity("kk nagar","chennai","tamilnadu","india"));
                employee.setProject(projects);
            }
            employeeRepo.saveAll(employees);
        }
}

