package tech.csm.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import tech.csm.dto.LoginRequestDto;
import tech.csm.dto.LoginResponseDto;
import tech.csm.security.JwtUtil;

@RestController
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/api/auth/login")
    public ResponseEntity<LoginResponseDto> login(
            @RequestBody LoginRequestDto request) {

        try {
            Authentication authentication =
                    authenticationManager.authenticate(
                            new UsernamePasswordAuthenticationToken(
                                    request.getUsername(),
                                    request.getPassword()
                            )
                    );

            UserDetails userDetails =
                    (UserDetails) authentication.getPrincipal();

            String role =
                    userDetails.getAuthorities()
                               .iterator()
                               .next()
                               .getAuthority()
                               .replace("ROLE_", "");

            String token =
                    jwtUtil.generateToken(
                            userDetails.getUsername(),
                            role
                    );

            return ResponseEntity.ok(
                    new LoginResponseDto(token, "Login successful")
            );

        } catch (AuthenticationException ex) {
            return ResponseEntity.status(401)
                    .body(new LoginResponseDto(null, "Invalid credentials"));
        }
    }

}
