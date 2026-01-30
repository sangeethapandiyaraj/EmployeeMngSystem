package com.example.EmployeeMngSystem.Service;

import com.example.EmployeeMngSystem.Controller.EmployeeController;
import com.example.EmployeeMngSystem.Entity.NewUser;
import com.example.EmployeeMngSystem.Repository.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsServiceImpl implements UserDetailsService {
    private Logger logger = LoggerFactory.getLogger(CustomUserDetailsServiceImpl.class);

@Autowired
private UserRepo userRepo;
@Autowired
private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        NewUser newUser = userRepo.findByUserName(userName);
        logger.info("userName:{}",newUser.getUserName());
        logger.info("password:{}",newUser.getPassword());
        UserDetails userDetails = new CustomUserDetailsImpl(newUser);
        return userDetails;
    }
    public NewUser addNewUser(NewUser user) {
       // user.setUserName(user.getUserName());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        user.setEmail(user.getEmail());
//        user.setRoles(user.getRoles());
        return userRepo.save(user);
    }
}
