package com.example.linhkien_store.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.Generated;

@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long userId;
  
  @Size(min = 5, max = 20, message = "First Name must be between 5 and 30 characters long")
  @Pattern(regexp = "^[a-zA-Z]*$", message = "First Name must not contain numbers or special characters")
  private String firstName;
  
  @Size(min = 5, max = 20, message = "Last Name must be between 5 and 30 characters long")
  @Pattern(regexp = "^[a-zA-Z]*$", message = "Last Name must not contain numbers or special characters")
  private String lastName;
  
  @Size(min = 10, max = 10, message = "Mobile Number must be exactly 10 digits long")
  @Pattern(regexp = "^\\d{10}$", message = "Mobile Number must contain only Numbers")
  private String mobileNumber;
  
  @Email
  @Column(unique = true, nullable = false)
  private String email;
  
  private String password;
  
  @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.EAGER)
  @JoinTable(name = "user_role", joinColumns = {@JoinColumn(name = "user_id")}, inverseJoinColumns = {@JoinColumn(name = "role_id")})
  private Set<Role> roles;
  
  @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  @JoinTable(name = "user_address", joinColumns = {@JoinColumn(name = "user_id")}, inverseJoinColumns = {@JoinColumn(name = "address_id")})
  private List<Address> addresses;
  
  @OneToOne(mappedBy = "user", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, orphanRemoval = true)
  private Cart cart;
  
  @Generated
  public void setUserId(Long userId) {
    this.userId = userId;
  }
  
  @Generated
  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }
  
  @Generated
  public void setLastName(String lastName) {
    this.lastName = lastName;
  }
  
  @Generated
  public void setMobileNumber(String mobileNumber) {
    this.mobileNumber = mobileNumber;
  }
  
  @Generated
  public void setEmail(String email) {
    this.email = email;
  }
  
  @Generated
  public void setPassword(String password) {
    this.password = password;
  }
  
  @Generated
  public void setRoles(Set<Role> roles) {
    this.roles = roles;
  }
  
  @Generated
  public void setAddresses(List<Address> addresses) {
    this.addresses = addresses;
  }
  
  @Generated
  public void setCart(Cart cart) {
    this.cart = cart;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.entity.User))
      return false; 
    com.example.linhkien_store.entity.User other = (com.example.linhkien_store.entity.User)o;
    if (!other.canEqual(this))
      return false; 
    Object this$userId = getUserId(), other$userId = other.getUserId();
    if ((this$userId == null) ? (other$userId != null) : !this$userId.equals(other$userId))
      return false; 
    Object this$firstName = getFirstName(), other$firstName = other.getFirstName();
    if ((this$firstName == null) ? (other$firstName != null) : !this$firstName.equals(other$firstName))
      return false; 
    Object this$lastName = getLastName(), other$lastName = other.getLastName();
    if ((this$lastName == null) ? (other$lastName != null) : !this$lastName.equals(other$lastName))
      return false; 
    Object this$mobileNumber = getMobileNumber(), other$mobileNumber = other.getMobileNumber();
    if ((this$mobileNumber == null) ? (other$mobileNumber != null) : !this$mobileNumber.equals(other$mobileNumber))
      return false; 
    Object this$email = getEmail(), other$email = other.getEmail();
    if ((this$email == null) ? (other$email != null) : !this$email.equals(other$email))
      return false; 
    Object this$password = getPassword(), other$password = other.getPassword();
    if ((this$password == null) ? (other$password != null) : !this$password.equals(other$password))
      return false; 
    List<Role> this$roles = (List<Role>)getRoles(), other$roles = (List<Role>)other.getRoles();
    if ((this$roles == null) ? (other$roles != null) : !this$roles.equals(other$roles))
      return false; 
    List<Address> this$addresses = (List<Address>)getAddresses(), other$addresses = (List<Address>)other.getAddresses();
    if ((this$addresses == null) ? (other$addresses != null) : !this$addresses.equals(other$addresses))
      return false; 
    Object this$cart = getCart(), other$cart = other.getCart();
    return !((this$cart == null) ? (other$cart != null) : !this$cart.equals(other$cart));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.entity.User;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $userId = getUserId();
    result = result * 59 + (($userId == null) ? 43 : $userId.hashCode());
    Object $firstName = getFirstName();
    result = result * 59 + (($firstName == null) ? 43 : $firstName.hashCode());
    Object $lastName = getLastName();
    result = result * 59 + (($lastName == null) ? 43 : $lastName.hashCode());
    Object $mobileNumber = getMobileNumber();
    result = result * 59 + (($mobileNumber == null) ? 43 : $mobileNumber.hashCode());
    Object $email = getEmail();
    result = result * 59 + (($email == null) ? 43 : $email.hashCode());
    Object $password = getPassword();
    result = result * 59 + (($password == null) ? 43 : $password.hashCode());
    List<Role> $roles = (List<Role>)getRoles();
    result = result * 59 + (($roles == null) ? 43 : $roles.hashCode());
    List<Address> $addresses = (List<Address>)getAddresses();
    result = result * 59 + (($addresses == null) ? 43 : $addresses.hashCode());
    Object $cart = getCart();
    return result * 59 + (($cart == null) ? 43 : $cart.hashCode());
  }
  
  @Generated
  public String toString() {
    return "User(userId=" + getUserId() + ", firstName=" + getFirstName() + ", lastName=" + getLastName() + ", mobileNumber=" + getMobileNumber() + ", email=" + getEmail() + ", password=" + getPassword() + ", roles=" + String.valueOf(getRoles()) + ", addresses=" + String.valueOf(getAddresses()) + ", cart=" + String.valueOf(getCart()) + ")";
  }
  
  @Generated
  public User() {
    this.roles = new HashSet<>();
    this.addresses = new ArrayList<>();
  }
  
  @Generated
  public User(Long userId, String firstName, String lastName, String mobileNumber, String email, String password, Set<Role> roles, List<Address> addresses, Cart cart) {
    this.roles = new HashSet<>();
    this.addresses = new ArrayList<>();
    this.userId = userId;
    this.firstName = firstName;
    this.lastName = lastName;
    this.mobileNumber = mobileNumber;
    this.email = email;
    this.password = password;
    this.roles = roles;
    this.addresses = addresses;
    this.cart = cart;
  }
  
  @Generated
  public Long getUserId() {
    return this.userId;
  }
  
  @Generated
  public String getFirstName() {
    return this.firstName;
  }
  
  @Generated
  public String getLastName() {
    return this.lastName;
  }
  
  @Generated
  public String getMobileNumber() {
    return this.mobileNumber;
  }
  
  @Generated
  public String getEmail() {
    return this.email;
  }
  
  @Generated
  public String getPassword() {
    return this.password;
  }
  
  @Generated
  public Set<Role> getRoles() {
    return this.roles;
  }
  
  @Generated
  public List<Address> getAddresses() {
    return this.addresses;
  }
  
  @Generated
  public Cart getCart() {
    return this.cart;
  }
}
