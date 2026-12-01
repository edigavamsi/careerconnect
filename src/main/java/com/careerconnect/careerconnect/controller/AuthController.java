package com.careerconnect.careerconnect.controller;

import com.careerconnect.careerconnect.entity.User;
import com.careerconnect.careerconnect.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private Map<String, Object> safe(User u) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", u.getId());
        m.put("name", u.getName());
        m.put("email", u.getEmail());
        m.put("role", u.getRole());
        return m;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already registered");
        }
        user.setRole("STUDENT");
        user.setPassword(encoder.encode(user.getPassword()));
        return ResponseEntity.ok(safe(userRepository.save(user)));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        Optional<User> opt = userRepository.findByEmail(body.get("email"));
        String raw = body.get("password");
        if (opt.isPresent() && raw != null) {
            User u = opt.get();
            String stored = u.getPassword();
            boolean ok = false;
            if (stored != null && stored.startsWith("$2")) {
                ok = encoder.matches(raw, stored);
            } else if (stored != null && stored.equals(raw)) {
                ok = true;
                u.setPassword(encoder.encode(raw));
                userRepository.save(u);
            }
            if (ok) {
                return ResponseEntity.ok(safe(u));
            }
        }
        return ResponseEntity.status(401).body("Invalid email or password");
    }
}