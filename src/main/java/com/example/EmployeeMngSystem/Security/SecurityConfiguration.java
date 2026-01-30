package com.example.EmployeeMngSystem.Security;

import com.example.EmployeeMngSystem.Service.CustomUserDetailsServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfiguration {

//    @Bean
//   public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder){

//        UserDetails userDetails =  User.builder()
//                .username("admin")
//                .password(passwordEncoder.encode("admin123"))
//                // {noop} indicates that no encoding is used
//                .roles("ADMIN")
//                .build();
//
//        UserDetails userDetails1 =  User.builder()
//                .username("user")
//                .password(passwordEncoder.encode("user123"))
//                .roles("USER")
//                .build();
//
//
//        return new InMemoryUserDetailsManager(userDetails,userDetails1);
//      return new CustomUserDetailsServiceImpl();
//   }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/employees/search","/employees/register").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults())
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }


    @Bean
    public PasswordEncoder getPasswordEncoder(){
        return new BCryptPasswordEncoder();
    }


}
