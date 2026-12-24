package com.shopsphere.controller;

import com.shopsphere.dto.*;
import com.shopsphere.service.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.util.*;
import org.springframework.http.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService users;
    private final AuthenticationManager auth;
    private final CsrfTokenRepository csrfTokens;
    public AuthController(UserService users, AuthenticationManager auth, CsrfTokenRepository csrfTokens) { this.users = users; this.auth = auth; this.csrfTokens = csrfTokens; }

    @GetMapping("/csrf")
    public Map<String, String> csrf(CsrfToken token) { return Map.of("headerName", token.getHeaderName(), "token", token.getToken()); }

    @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest body) { return users.register(body); }

    @PostMapping("/login")
    public UserResponse login(@Valid @RequestBody LoginRequest body, HttpServletRequest request, HttpServletResponse response) {
        var authentication = auth.authenticate(new UsernamePasswordAuthenticationToken(body.email().trim(), body.password()));
        var context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);
        request.getSession();
        request.changeSessionId(); // blocks session fixation
        csrfTokens.saveToken(null, request, response); // browser must fetch a new token
        new HttpSessionSecurityContextRepository().saveContext(context, request, response);
        return users.profile(authentication.getName());
    }
}
