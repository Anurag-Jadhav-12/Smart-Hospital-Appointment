package com.hack.platform.admin;

import com.hack.platform.admin.dto.LoginRequest;
import com.hack.platform.admin.dto.LoginResponse;
import com.hack.platform.security.JwtService;
import java.util.Optional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
  private final AdminRepository adminRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;

  public AuthService(AdminRepository adminRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
    this.adminRepository = adminRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtService = jwtService;
  }

  public LoginResponse login(LoginRequest req) {
    Optional<Admin> adminOpt = adminRepository.findByEmail(req.getEmail().toLowerCase().trim());
    if (adminOpt.isEmpty()) throw new RuntimeException("Invalid credentials");

    Admin admin = adminOpt.get();
    if (!passwordEncoder.matches(req.getPassword(), admin.getPasswordHash())) {
      throw new RuntimeException("Invalid credentials");
    }

    String token = jwtService.generateToken(admin.getEmail());
    return new LoginResponse(token);
  }
}