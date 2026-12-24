package com.shopsphere.config;

import com.shopsphere.entity.Role;
import com.shopsphere.entity.User;
import com.shopsphere.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Creates development-only demo accounts once. Remove before deploying. */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner demoUsers(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            create(users, encoder, "Demo Admin", "admin@shopsphere.local", "Admin@123", Role.ADMIN);
            create(users, encoder, "Demo Customer", "customer@shopsphere.local", "Customer@123", Role.CUSTOMER);
        };
    }

    private void create(UserRepository users, PasswordEncoder encoder, String name,
                        String email, String password, Role role) {
        if (users.existsByEmailIgnoreCase(email)) return;
        User user = new User();
        user.setFullName(name);
        user.setEmail(email);
        user.setPasswordHash(encoder.encode(password));
        user.setRole(role);
        users.save(user);
    }
}
