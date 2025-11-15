package com.example.linhkien_store.service;

import org.springframework.security.core.userdetails.UserDetails;

import com.example.linhkien_store.payloads.UserDTO;
import com.example.linhkien_store.payloads.UserResponse;

public interface UserService {
  UserDTO updateUserRoles(Long paramLong1, Long paramLong2);
  
  UserDTO registerUser(UserDTO paramUserDTO);
  
  UserResponse getAllUsers(Integer paramInteger1, Integer paramInteger2, String paramString1, String paramString2);
  
  UserDTO getUserById(Long paramLong);
  
  UserDTO getUserByEmail(String paramString);
  
  UserDTO updateUser(Long paramLong, UserDTO paramUserDTO);
  
  String deleteUser(Long paramLong);
}
