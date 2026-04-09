package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@SpringBootApplication
public class Skill15Application {

    public static void main(String[] args) {
        SpringApplication.run(Skill15Application.class, args);
    }

    // Seed default ADMIN and EMPLOYEE users on startup
    @Bean
    CommandLineRunner initUsers(UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            if (userRepo.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole("ADMIN");
                userRepo.save(admin);
                System.out.println("✅ Default ADMIN user created (admin / admin123)");
            }

            if (userRepo.findByUsername("employee").isEmpty()) {
                User emp = new User();
                emp.setUsername("employee");
                emp.setPassword(encoder.encode("emp123"));
                emp.setRole("EMPLOYEE");
                userRepo.save(emp);
                System.out.println("✅ Default EMPLOYEE user created (employee / emp123)");
            }
        };
    }
}