package com.example.linhkien_store.security;

import com.auth0.jwt.exceptions.JWTVerificationException;
import com.example.linhkien_store.security.JWTUtil;
import com.example.linhkien_store.service.impl.UserDetailsServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

@Service
public class JWTFilter extends OncePerRequestFilter {
  @Autowired
  private JWTUtil jwtUtil;
  
  @Autowired
  private UserDetailsServiceImpl userDetailsServiceImpl;
  
  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
    String authHeader = request.getHeader("Authorization");
    if (authHeader != null && !authHeader.isBlank() && authHeader.startsWith("Bearer ")) {
      String jwt = authHeader.substring(7);
      if (jwt == null || jwt.isBlank()) {
        response.sendError(400, "Invlaid JWT token in Bearer Header");
      } else {
        try {
          String email = this.jwtUtil.validateTokenAndRetrieveSubject(jwt);
          UserDetails userDetails = this.userDetailsServiceImpl.loadUserByUsername(email);
          UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(email, userDetails.getPassword(), userDetails.getAuthorities());
          if (SecurityContextHolder.getContext().getAuthentication() == null)
            SecurityContextHolder.getContext().setAuthentication((Authentication)usernamePasswordAuthenticationToken); 
        } catch (JWTVerificationException e) {
          response.sendError(400, "Invalid JWT Token");
        } 
      } 
    } 
    filterChain.doFilter((ServletRequest)request, (ServletResponse)response);
  }
}
