package com.sg_pharma.ticketing_platform.config;

import com.sg_pharma.ticketing_platform.entity.Department;
import com.sg_pharma.ticketing_platform.entity.User;
import com.sg_pharma.ticketing_platform.entity.enums.Role;
import com.sg_pharma.ticketing_platform.repository.DepartmentRepository;
import com.sg_pharma.ticketing_platform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if(userRepository.count() > 0){
            return;
        }

        User manager = User.builder()
                .name("IT Manager")
                .email("manager@company.com")
                .password(passwordEncoder.encode("123456"))
                .role(Role.ROLE_MANAGER)
                .build();

        userRepository.save(manager);

        Department itDepartment =
                Department.builder()
                        .name("IT")
                        .manager(manager)
                        .build();

        departmentRepository.save(itDepartment);
    }
}
