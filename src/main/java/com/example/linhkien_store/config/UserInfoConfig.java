package com.example.linhkien_store.config;

import com.example.linhkien_store.entity.User;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Generated;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class UserInfoConfig implements UserDetails {
  private static final long serialVersionUID = 1L;

  private String email;

  private String password;

  private List<GrantedAuthority> authorities;

  @Generated
  public void setEmail(String email) {
    this.email = email;
  }

  @Generated
  public void setPassword(String password) {
    this.password = password;
  }

  @Generated
  public void setAuthorities(List<GrantedAuthority> authorities) {
    this.authorities = authorities;
  }

  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true;
    if (!(o instanceof com.example.linhkien_store.config.UserInfoConfig))
      return false;
    com.example.linhkien_store.config.UserInfoConfig other = (com.example.linhkien_store.config.UserInfoConfig) o;
    if (!other.canEqual(this))
      return false;
    Object this$email = getEmail(), other$email = other.getEmail();
    if ((this$email == null) ? (other$email != null) : !this$email.equals(other$email))
      return false;
    Object this$password = getPassword(), other$password = other.getPassword();
    if ((this$password == null) ? (other$password != null) : !this$password.equals(other$password))
      return false;
    List<? extends GrantedAuthority> this$authorities = (List<? extends GrantedAuthority>) getAuthorities(),
        other$authorities = (List<? extends GrantedAuthority>) other.getAuthorities();
    return !((this$authorities == null) ? (other$authorities != null) : !this$authorities.equals(other$authorities));
  }

  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.config.UserInfoConfig;
  }

  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $email = getEmail();
    result = result * 59 + (($email == null) ? 43 : $email.hashCode());
    Object $password = getPassword();
    result = result * 59 + (($password == null) ? 43 : $password.hashCode());
    List<? extends GrantedAuthority> $authorities = (List<? extends GrantedAuthority>) getAuthorities();
    return result * 59 + (($authorities == null) ? 43 : $authorities.hashCode());
  }

  @Generated
  public String toString() {
    return "UserInfoConfig(email=" + getEmail() + ", password=" + getPassword() + ", authorities="
        + String.valueOf(getAuthorities()) + ")";
  }

  @Generated
  public UserInfoConfig() {
  }

  @Generated
  public UserInfoConfig(String email, String password, List<GrantedAuthority> authorities) {
    this.email = email;
    this.password = password;
    this.authorities = authorities;
  }

  @Generated
  public String getEmail() {
    return this.email;
  }

  @Generated
  public String getPassword() {
    return this.password;
  }

  public UserInfoConfig(User user) {
    this.email = user.getEmail();
    this.password = user.getPassword();
    this.authorities = user.getRoles().stream()
        .map(role -> (GrantedAuthority) new SimpleGrantedAuthority(role.getRoleName()))
        .collect(Collectors.toList());
  }

  public Collection<? extends GrantedAuthority> getAuthorities() {
    return this.authorities;
  }

  public String getUsername() {
    return this.email;
  }

  public boolean isAccountNonExpired() {
    return true;
  }

  public boolean isAccountNonLocked() {
    return true;
  }

  public boolean isCredentialsNonExpired() {
    return true;
  }

  public boolean isEnabled() {
    return true;
  }
}
