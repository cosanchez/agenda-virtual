package org.coss.service;

import jakarta.transaction.Transactional;
import org.coss.dto.LoginRequest;
import org.coss.dto.RegisterRequest;
import org.coss.entity.Roles;
import org.coss.entity.Users;
import org.coss.repository.RoleRepository;
import org.coss.repository.UserRepository;
import org.coss.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Transactional
    public void register(RegisterRequest request) {

        Roles role = roleRepository.findByName("CLIENT")
                .orElseGet(() -> {
                    Roles newRole = new Roles();
                    newRole.setName("CLIENT");
                    return roleRepository.save(newRole);
                });

        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(Set.of(role));

        userRepository.save(user);
    }

    public String login(LoginRequest request) {
        Users user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        Set<String> roles = user.getRoles()
                .stream()
                .map(role -> role.getName())
                .collect(Collectors.toSet());

        return jwtUtil.generateToken(user.getUsername(),roles);
    }
}