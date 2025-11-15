package com.example.linhkien_store.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import java.util.Date;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JWTUtil {
  @Value("${jwt_secret}")
  private String secret;
  
  public String generateToken(String email) throws IllegalArgumentException, JWTCreationException {
    return JWT.create()
      .withSubject("User Details")
      .withClaim("email", email)
      .withIssuedAt(new Date())
      .withIssuer("Event Scheduler")
      .sign(Algorithm.HMAC256(this.secret));
  }
  
  public String validateTokenAndRetrieveSubject(String token) throws JWTVerificationException {
    JWTVerifier jWTVerifier = JWT.require(Algorithm.HMAC256(this.secret)).withSubject("User Details").withIssuer("Event Scheduler").build();
    DecodedJWT jwt = jWTVerifier.verify(token);
    return jwt.getClaim("email").asString();
  }
}
