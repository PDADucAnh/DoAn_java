package com.example.linhkien_store.controller;

import com.example.linhkien_store.exceptions.UserNotFoundException;
import com.example.linhkien_store.payloads.LoginCredentials;
import com.example.linhkien_store.payloads.UserDTO;
import com.example.linhkien_store.security.JWTUtil;
import com.example.linhkien_store.service.UserService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

import java.util.Collections;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({ "/api" })
@SecurityRequirement(name = "E-Commerce Application")
@CrossOrigin(origins = { "*" }, allowedHeaders = { "*" })
public class AuthController {
  @Autowired
  private UserService userService;

  @Autowired
  private JWTUtil jwtUtil;

  @Autowired
  private AuthenticationManager authenticationManager;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @PostMapping({ "/register" })
  public ResponseEntity<Map<String, Object>> registerHandler(@Valid @RequestBody UserDTO user)
      throws UserNotFoundException {
    String encodedPass = this.passwordEncoder.encode(user.getPassword());
    user.setPassword(encodedPass);
    UserDTO userDTO = this.userService.registerUser(user);
    String token = this.jwtUtil.generateToken(userDTO.getEmail());
    return new ResponseEntity(Collections.singletonMap("jwt-token", token), (HttpStatusCode) HttpStatus.CREATED);
  }

  @PostMapping({ "/login" })
  public Map<String, Object> loginHandler(@Valid @RequestBody LoginCredentials credentials) {
    UsernamePasswordAuthenticationToken authCredentials = new UsernamePasswordAuthenticationToken(
        credentials.getEmail(), credentials.getPassword());
    this.authenticationManager.authenticate((Authentication) authCredentials);
    String token = this.jwtUtil.generateToken(credentials.getEmail());
    return Collections.singletonMap("jwt-token", token);
  }

}
