package com.ddominguez.events.planner.api.controller;

import com.ddominguez.events.planner.api.domain.Role;
import com.ddominguez.events.planner.api.domain.User;
import com.ddominguez.events.planner.api.dto.JwtAuthResponseDto;
import com.ddominguez.events.planner.api.dto.LoginDto;
import com.ddominguez.events.planner.api.dto.RegisterDto;
import com.ddominguez.events.planner.api.mapper.UserMapper;
import com.ddominguez.events.planner.api.repository.RoleRepository;
import com.ddominguez.events.planner.api.repository.UserRepository;
import com.ddominguez.events.planner.api.security.jwt.JwtGenerator;
import java.util.Collections;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
  private final AuthenticationManager authenticationManager;
  private final JwtGenerator jwtGenerator;
  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final PasswordEncoder passwordEncoder;
  private final UserMapper userMapper;

  @PostMapping("/login")
  public ResponseEntity<JwtAuthResponseDto> login(@RequestBody LoginDto loginDto) {
    Authentication authentication =
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginDto.getUsername(), loginDto.getPassword()));
    SecurityContextHolder.getContext().setAuthentication(authentication);

    String jwt = jwtGenerator.generateJwtToken(authentication);

    return new ResponseEntity<>(new JwtAuthResponseDto(jwt), HttpStatus.OK);
  }

  @PostMapping("/register")
  public ResponseEntity<String> register(@RequestBody RegisterDto registerDto) {
    if (userRepository.existsByUsername(registerDto.getUsername())) {
      return new ResponseEntity<>("Username is already taken!", HttpStatus.BAD_REQUEST);
    }
    if (userRepository.existsByEmail(registerDto.getEmail())) {
      return new ResponseEntity<>("Email is already taken!", HttpStatus.BAD_REQUEST);
    }

    User user = userMapper.registerDtoToUser(registerDto);
    user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

    Role roles =
        roleRepository
            .findByName("ROLE_USER")
            .orElseThrow(() -> new RuntimeException("Role for user not found"));

    user.setRoles(Collections.singleton(roles));

    userRepository.save(user);

    return new ResponseEntity<>("User registered successfully!", HttpStatus.CREATED);
  }
}
