package com.example.linhkien_store.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

@Entity
@Table(name = "addresses")
public class Address {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long addressId;
  
  @NotBlank
  @Size(min = 5, message = "Street name must contain atleast 5 characters")
  private String street;
  
  @NotBlank
  @Size(min = 5, message = "Building name must contain atleast 5 characters")
  private String buildingName;
  
  @NotBlank
  @Size(min = 4, message = "City name must contain atleast 4 characters")
  private String city;
  
  @NotBlank
  @Size(min = 2, message = "State name must contain atleast 2 characters")
  private String state;
  
  @NotBlank
  @Size(min = 2, message = "Country name must contain atleast 2 characters")
  private String country;
  
  @NotBlank
  @Size(min = 6, message = "Pincode must contain atleast 6 characters")
  private String pincode;
  
  @Generated
  public void setAddressId(Long addressId) {
    this.addressId = addressId;
  }
  
  @Generated
  public void setStreet(String street) {
    this.street = street;
  }
  
  @Generated
  public void setBuildingName(String buildingName) {
    this.buildingName = buildingName;
  }
  
  @Generated
  public void setCity(String city) {
    this.city = city;
  }
  
  @Generated
  public void setState(String state) {
    this.state = state;
  }
  
  @Generated
  public void setCountry(String country) {
    this.country = country;
  }
  
  @Generated
  public void setPincode(String pincode) {
    this.pincode = pincode;
  }
  
  @Generated
  public void setUsers(List<User> users) {
    this.users = users;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.entity.Address))
      return false; 
    com.example.linhkien_store.entity.Address other = (com.example.linhkien_store.entity.Address)o;
    if (!other.canEqual(this))
      return false; 
    Object this$addressId = getAddressId(), other$addressId = other.getAddressId();
    if ((this$addressId == null) ? (other$addressId != null) : !this$addressId.equals(other$addressId))
      return false; 
    Object this$street = getStreet(), other$street = other.getStreet();
    if ((this$street == null) ? (other$street != null) : !this$street.equals(other$street))
      return false; 
    Object this$buildingName = getBuildingName(), other$buildingName = other.getBuildingName();
    if ((this$buildingName == null) ? (other$buildingName != null) : !this$buildingName.equals(other$buildingName))
      return false; 
    Object this$city = getCity(), other$city = other.getCity();
    if ((this$city == null) ? (other$city != null) : !this$city.equals(other$city))
      return false; 
    Object this$state = getState(), other$state = other.getState();
    if ((this$state == null) ? (other$state != null) : !this$state.equals(other$state))
      return false; 
    Object this$country = getCountry(), other$country = other.getCountry();
    if ((this$country == null) ? (other$country != null) : !this$country.equals(other$country))
      return false; 
    Object this$pincode = getPincode(), other$pincode = other.getPincode();
    if ((this$pincode == null) ? (other$pincode != null) : !this$pincode.equals(other$pincode))
      return false; 
    List<User> this$users = (List<User>)getUsers(), other$users = (List<User>)other.getUsers();
    return !((this$users == null) ? (other$users != null) : !this$users.equals(other$users));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.entity.Address;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $addressId = getAddressId();
    result = result * 59 + (($addressId == null) ? 43 : $addressId.hashCode());
    Object $street = getStreet();
    result = result * 59 + (($street == null) ? 43 : $street.hashCode());
    Object $buildingName = getBuildingName();
    result = result * 59 + (($buildingName == null) ? 43 : $buildingName.hashCode());
    Object $city = getCity();
    result = result * 59 + (($city == null) ? 43 : $city.hashCode());
    Object $state = getState();
    result = result * 59 + (($state == null) ? 43 : $state.hashCode());
    Object $country = getCountry();
    result = result * 59 + (($country == null) ? 43 : $country.hashCode());
    Object $pincode = getPincode();
    result = result * 59 + (($pincode == null) ? 43 : $pincode.hashCode());
    List<User> $users = (List<User>)getUsers();
    return result * 59 + (($users == null) ? 43 : $users.hashCode());
  }
  
  @Generated
  public String toString() {
    return "Address(addressId=" + getAddressId() + ", street=" + getStreet() + ", buildingName=" + getBuildingName() + ", city=" + getCity() + ", state=" + getState() + ", country=" + getCountry() + ", pincode=" + getPincode() + ", users=" + String.valueOf(getUsers()) + ")";
  }
  
  @Generated
  public Address(Long addressId, String street, String buildingName, String city, String state, String country, String pincode, List<User> users) {
    this.addressId = addressId;
    this.street = street;
    this.buildingName = buildingName;
    this.city = city;
    this.state = state;
    this.country = country;
    this.pincode = pincode;
    this.users = users;
  }
  
  @Generated
  public Long getAddressId() {
    return this.addressId;
  }
  
  @Generated
  public String getStreet() {
    return this.street;
  }
  
  @Generated
  public String getBuildingName() {
    return this.buildingName;
  }
  
  @Generated
  public String getCity() {
    return this.city;
  }
  
  @Generated
  public String getState() {
    return this.state;
  }
  
  @Generated
  public String getCountry() {
    return this.country;
  }
  
  @Generated
  public String getPincode() {
    return this.pincode;
  }
  
  @ManyToMany(mappedBy = "addresses")
  private List<User> users = new ArrayList<>();
  
  @Generated
  public List<User> getUsers() {
    return this.users;
  }
  
  public Address(String country, String state, String city, String pincode, String street, String buildingName) {
    this.country = country;
    this.state = state;
    this.city = city;
    this.pincode = pincode;
    this.street = street;
    this.buildingName = buildingName;
  }
  
  @Generated
  public Address() {}
}
