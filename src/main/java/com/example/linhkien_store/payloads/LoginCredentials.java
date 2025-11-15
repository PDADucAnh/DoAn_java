package com.example.linhkien_store.payloads;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import lombok.Generated;

public class LoginCredentials {
  @Email
  @Column(unique = true, nullable = false)
  private String email;
  
  private String password;
  
  @Generated
  public void setEmail(String email) {
    this.email = email;
  }
  
  @Generated
  public void setPassword(String password) {
    this.password = password;
  }
  
  @Generated
  @Override
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.payloads.LoginCredentials))
      return false; 
    com.example.linhkien_store.payloads.LoginCredentials other = (com.example.linhkien_store.payloads.LoginCredentials)o;
    if (!other.canEqual(this))
      return false; 
    Object this$email = getEmail(), other$email = other.getEmail();
    if ((this$email == null) ? (other$email != null) : !this$email.equals(other$email))
      return false; 
    Object this$password = getPassword(), other$password = other.getPassword();
    return !((this$password == null) ? (other$password != null) : !this$password.equals(other$password));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.payloads.LoginCredentials;
  }
  
  @Generated
  @Override
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $email = getEmail();
    result = result * 59 + (($email == null) ? 43 : $email.hashCode());
    Object $password = getPassword();
    return result * 59 + (($password == null) ? 43 : $password.hashCode());
  }
  
  @Generated
  @Override
  public String toString() {
    return "LoginCredentials(email=" + getEmail() + ", password=" + getPassword() + ")";
  }
  
  @Generated
  public LoginCredentials() {}
  
  @Generated
  public LoginCredentials(String email, String password) {
    this.email = email;
    this.password = password;
  }
  
  @Generated
  public String getEmail() {
    return this.email;
  }
  
  @Generated
  public String getPassword() {
    return this.password;
  }
}
