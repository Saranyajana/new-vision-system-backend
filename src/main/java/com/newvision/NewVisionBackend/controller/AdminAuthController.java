package com.newvision.NewVisionBackend.controller;

import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminAuthController {

    private final AuthenticationManager authenticationManager;

    private final SecurityContextRepository securityContextRepository =
            new HttpSessionSecurityContextRepository();

    public AdminAuthController(
            AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    public record LoginRequest(
            String username,
            String password) {
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest loginRequest,
            HttpServletRequest request,
            HttpServletResponse response) {


try {

    System.out.println("LOGIN USERNAME RECEIVED: ["
            + loginRequest.username() + "]");

    System.out.println("LOGIN PASSWORD LENGTH: "
            + (loginRequest.password() == null
            ? "NULL" : loginRequest.password().length()));

    Authentication authentication =
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.username(),
                    loginRequest.password()
                )
            );

    SecurityContext context =
            SecurityContextHolder.createEmptyContext();


            context.setAuthentication(authentication);

            SecurityContextHolder.setContext(context);

            request.getSession(true);

            securityContextRepository.saveContext(
                    context, request, response);

            return ResponseEntity.ok(Map.of(
                    "message", "Admin login successful",
                    "username", authentication.getName()
            ));

        } catch (AuthenticationException exception) {

            System.out.println("LOGIN ERROR TYPE: "
                    + exception.getClass().getName());

            System.out.println("LOGIN ERROR MESSAGE: "
                    + exception.getMessage());

            SecurityContextHolder.clearContext();
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                        "message", "Invalid username or password"
                    ));
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(
            HttpServletRequest request) {

        var session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        SecurityContextHolder.clearContext();

        return ResponseEntity.ok(Map.of(
                "message", "Admin logged out successfully"
        ));
    }

    @GetMapping("/me")
    public ResponseEntity<?> currentAdmin(
            Authentication authentication) {

        return ResponseEntity.ok(Map.of(
                "authenticated", true,
                "username", authentication.getName()
        ));
    }
}
