package com.example.linhkien_store.controller;

import com.example.linhkien_store.payloads.UserDTO;
import com.example.linhkien_store.payloads.UserResponse;
import com.example.linhkien_store.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api"})
@SecurityRequirement(name = "E-Commerce Application")
@CrossOrigin(origins = {"*"})
public class UserController {
  @Autowired
  private UserService userService;
  
  @GetMapping({"/admin/users"})
  public ResponseEntity<UserResponse> getUsers(@RequestParam(name = "pageNumber", defaultValue = "0", required = false) Integer pageNumber, @RequestParam(name = "pageSize", defaultValue = "5", required = false) Integer pageSize, @RequestParam(name = "sortBy", defaultValue = "userId", required = false) String sortBy, @RequestParam(name = "sortOrder", defaultValue = "asc", required = false) String sortOrder) {
    UserResponse userResponse = this.userService.getAllUsers(pageNumber, pageSize, sortBy, sortOrder);
    return new ResponseEntity(userResponse, (HttpStatusCode)HttpStatus.OK);
  }
  
  @GetMapping({"/public/users/{userId}"})
  public ResponseEntity<UserDTO> getUser(@PathVariable Long userId) {
    UserDTO user = this.userService.getUserById(userId);
    return new ResponseEntity(user, (HttpStatusCode)HttpStatus.OK);
  }
  
  @GetMapping({"/public/users/email/{email}"})
  public ResponseEntity<UserDTO> getUserEmail(@PathVariable String email) {
    UserDTO user = this.userService.getUserByEmail(email);
    return new ResponseEntity(user, (HttpStatusCode)HttpStatus.OK);
  }
  
  @PutMapping({"/public/users/{userId}"})
  public ResponseEntity<UserDTO> updateUser(@RequestBody UserDTO userDTO, @PathVariable Long userId) {
    UserDTO updatedUser = this.userService.updateUser(userId, userDTO);
    return new ResponseEntity(updatedUser, (HttpStatusCode)HttpStatus.OK);
  }
  
  @PutMapping({"/public/users/role/{userId}/{roleId}"})
  public ResponseEntity<UserDTO> updateRoleUser(@PathVariable Long roleId, @PathVariable Long userId) {
    UserDTO updatedUser = this.userService.updateUserRoles(userId, roleId);
    return new ResponseEntity(updatedUser, (HttpStatusCode)HttpStatus.OK);
  }
  
  @DeleteMapping({"/admin/users/{userId}"})
  public ResponseEntity<String> deleteUser(@PathVariable Long userId) {
    String status = this.userService.deleteUser(userId);
    return new ResponseEntity(status, (HttpStatusCode)HttpStatus.OK);
  }
}
