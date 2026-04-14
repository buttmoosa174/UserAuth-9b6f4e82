package com.example.userAuth.init;

import com.example.userAuth.model.Role;
import com.example.userAuth.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepo;

    @Override
    public void run(String... args) {

        if (roleRepo.findByName(Role.RoleName.ROLE_USER).isEmpty()) {
            Role user = new Role();
            user.setName(Role.RoleName.ROLE_USER);
            roleRepo.save(user);
        }

        if (roleRepo.findByName(Role.RoleName.ROLE_ADMIN).isEmpty()) {
            Role admin = new Role();
            admin.setName(Role.RoleName.ROLE_ADMIN);
            roleRepo.save(admin);
        }
    }
}