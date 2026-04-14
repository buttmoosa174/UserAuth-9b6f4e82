package com.example.userAuth.controller;
import com.example.userAuth.dto.JwtResponse;
import com.example.userAuth.dto.LoginRequest;
import com.example.userAuth.dto.SignupRequest;
import com.example.userAuth.model.Role;
import com.example.userAuth.model.User;
import com.example.userAuth.repository.RoleRepository;
import com.example.userAuth.repository.UserRepository;
import com.example.userAuth.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Set;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwt;

    @PostMapping("/signup")
    public String signup(@RequestBody SignupRequest req) {

        if (userRepo.existsByUsername(req.getUsername()))
            return "User exists";

        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(encoder.encode(req.getPassword()));

        Role role = roleRepo.findByName(Role.RoleName.ROLE_USER)
                .orElseThrow();

        user.setRoles(Set.of(role));

        userRepo.save(user);

        return "Registered";
    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest req) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getUsername(), req.getPassword())
        );

        return new JwtResponse(jwt.generateToken(req.getUsername()));
    }

}
