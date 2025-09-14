package com.example.internetbankingdemoapi.configuration;

import com.example.internetbankingdemoapi.entity.PermissionEntity;
import com.example.internetbankingdemoapi.entity.RoleEntity;
import com.example.internetbankingdemoapi.repository.PermissionRepository;
import com.example.internetbankingdemoapi.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(RoleRepository roleRepo, PermissionRepository permRepo) {
        return args -> {
            if (roleRepo.count() == 0 && permRepo.count() == 0) {
                // create permissions
                PermissionEntity readUser = new PermissionEntity();
                readUser.setName("READ_USER");
                readUser.setCategory("USER");

                PermissionEntity createUser = new PermissionEntity();
                createUser.setName("CREATE_USER");
                createUser.setCategory("USER");

                PermissionEntity updateUser = new PermissionEntity();
                updateUser.setName("UPDATE_USER");
                updateUser.setCategory("USER");

                PermissionEntity deleteUser = new PermissionEntity();
                deleteUser.setName("DELETE_USER");
                deleteUser.setCategory("USER");

                permRepo.save(readUser);
                permRepo.save(createUser);
                permRepo.save(updateUser);
                permRepo.save(deleteUser);

                // create roles
                RoleEntity admin = new RoleEntity();
                admin.setName("ADMIN");
                admin.getPermissions().add(readUser);
                admin.getPermissions().add(createUser);
                admin.getPermissions().add(updateUser);
                admin.getPermissions().add(deleteUser);

                roleRepo.save(admin);
            }
        };
    }
}
