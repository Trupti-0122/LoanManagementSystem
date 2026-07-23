package com.LoanManagementSystem.Config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.LoanManagementSystem.Entity.Role;
import com.LoanManagementSystem.Enums.RoleName;
import com.LoanManagementSystem.Repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class RoleSeeder implements CommandLineRunner{

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {

        createRole(RoleName.ADMIN, "System Administrator");
        createRole(RoleName.EMPLOYEE, "Bank Employee");
        createRole(RoleName.CUSTOMER, "Customer");
    }

    private void createRole(RoleName roleName, String description) {

        if (!roleRepository.existsByRoleName(roleName)) {

            Role role = Role.builder()
                    .roleName(roleName)
                    .description(description)
                    .build();

            roleRepository.save(role);
        }
    }
}
