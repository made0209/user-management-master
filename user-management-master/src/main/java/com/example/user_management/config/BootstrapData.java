package com.example.user_management.config;

import com.example.user_management.entity.UserApp;
import com.example.user_management.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {
    private final UserRepository userRepository;

    public BootstrapData(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private void createUsers(){
        UserApp u1 = new UserApp();
        u1.setName("Roger");
        u1.setLastname("Beltran");
        u1.setUsername("rbeltranv");
        u1.setEmail("rbeltranv@est.ups.edu.ec");
        u1.setPassword("roger123");

        UserApp u2 = new UserApp();
        u2.setName("Administrador");
        u2.setLastname("");
        u2.setUsername("admin1");
        u2.setEmail("admin1@ups.com");
        u2.setPassword("admin123");

        userRepository.save(u1);
        userRepository.save(u2);
    }


    @Override
    public void run(String... args) throws Exception {
        createUsers();
        System.out.println("Number of users: " + userRepository.count());
    }
}
