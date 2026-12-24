package com.shopsphere.controller;

import com.shopsphere.dto.*;
import com.shopsphere.service.*;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {
    private final UserService users;
    public ProfileController(UserService users) { this.users = users; }

    @GetMapping
    public UserResponse get(Principal me) { return users.profile(me.getName()); }
    @PutMapping
    public UserResponse update(Principal me, @Valid @RequestBody ProfileRequest body) { return users.update(me.getName(), body); }
}
