package com.example.linhkien_store.service.impl;

import com.example.linhkien_store.entity.User;
import com.example.linhkien_store.exceptions.ResourceNotFoundException;
import com.example.linhkien_store.repository.UserRepo;
import java.util.Optional;
import java.util.function.Function;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
  @Autowired
  private UserRepo userRepo;
  
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    Optional<User> user = this.userRepo.findByEmail(username);
    return (UserDetails)user.map(com.example.linhkien_store.config.UserInfoConfig::new).orElseThrow(() -> new ResourceNotFoundException("User", "email", username));
  }
}
