package com.sudhir.paypalUser.controller;

import com.sudhir.paypalUser.config.JwtUtil;
import com.sudhir.paypalUser.dto.JwtResponse;
import com.sudhir.paypalUser.dto.LoginRequest;
import com.sudhir.paypalUser.dto.SignupRequest;
import com.sudhir.paypalUser.model.UserModel;
import com.sudhir.paypalUser.repository.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request){
        Optional<UserModel> existingUser = userRepo.findByEmail(request.getEmail());
        if(existingUser.isPresent()){
            return ResponseEntity.badRequest().body("User already exits");
        }

        UserModel user = new UserModel();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole("ROLE_USER");
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        UserModel savedUser = userRepo.save(user);
        return ResponseEntity.ok("User registered Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request){
        Optional<UserModel> userOpt= userRepo.findByEmail(request.getEmail());
        if(userOpt.isEmpty()){
            return ResponseEntity.status(401).body("User not found");
        }
        UserModel user = userOpt.get();
        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            return ResponseEntity.status(401).body("Invalid password");
        }

        Map<String,Object> claims = new HashMap<>();
        claims.put("role",user.getRole());

        // token generation
        String token = jwtUtil.generateToken(claims, user.getEmail());

        return ResponseEntity.ok(new JwtResponse(token));
    }
}
