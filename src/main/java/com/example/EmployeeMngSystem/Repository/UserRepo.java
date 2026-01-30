package com.example.EmployeeMngSystem.Repository;

import com.example.EmployeeMngSystem.Entity.NewUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<NewUser,Integer> {
    NewUser findByUserName(String userName);
}
