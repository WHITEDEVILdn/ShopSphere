package com.shopsphere.service;

import com.shopsphere.dto.*;
import com.shopsphere.entity.*;
import com.shopsphere.exception.*;
import com.shopsphere.repository.*;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final DtoMapper mapper;
    public UserService(UserRepository users, PasswordEncoder encoder, DtoMapper mapper) {
        this.users = users; this.encoder = encoder; this.mapper = mapper;
    }
    public UserResponse register(RegisterRequest r) {
        String email = r.email().trim().toLowerCase();
        if (users.existsByEmailIgnoreCase(email)) throw new ApiException(HttpStatus.CONFLICT, "Email is already registered");
        User user = new User();
        user.setFullName(r.fullName().trim());
        user.setEmail(email);
        user.setPasswordHash(encoder.encode(r.password()));
        return mapper.user(users.save(user));
    }
    public User find(String email) {
        return users.findByEmailIgnoreCase(email)
            .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Please sign in again"));
    }
    public UserResponse profile(String email) { return mapper.user(find(email)); }

    public UserResponse update(String email, ProfileRequest r) {
        User u = find(email);
        u.setFullName(r.fullName()); u.setPhone(r.phone()); u.setAddress(r.address());
        u.setCity(r.city()); u.setState(r.state()); u.setPincode(r.pincode());
        return mapper.user(u);
    }
}
