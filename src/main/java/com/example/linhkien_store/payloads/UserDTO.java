package com.example.linhkien_store.payloads;

import com.example.linhkien_store.entity.Role;
import com.example.linhkien_store.payloads.AddressDTO;
import com.example.linhkien_store.payloads.CartDTO;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import lombok.Generated;

public class UserDTO {
    private Long userId;

    private String firstName;

    private String lastName;

    private String mobileNumber;

    private String email;

    private String password;

    private Set<Role> roles;

    private AddressDTO address;

    private CartDTO cart;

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
    public void setAddress(AddressDTO address) {
        this.address = address;
    }

    @Generated
    public void setCart(CartDTO cart) {
        this.cart = cart;
    }

    @Generated
    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof com.example.linhkien_store.payloads.UserDTO))
            return false;
        com.example.linhkien_store.payloads.UserDTO other = (com.example.linhkien_store.payloads.UserDTO) o;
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
        List<Role> this$roles = (List<Role>) getRoles(), other$roles = (List<Role>) other.getRoles();
        if ((this$roles == null) ? (other$roles != null) : !this$roles.equals(other$roles))
            return false;
        Object this$address = getAddress(), other$address = other.getAddress();
        if ((this$address == null) ? (other$address != null) : !this$address.equals(other$address))
            return false;
        Object this$cart = getCart(), other$cart = other.getCart();
        return !((this$cart == null) ? (other$cart != null) : !this$cart.equals(other$cart));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof com.example.linhkien_store.payloads.UserDTO;
    }

    @Generated
    @Override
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
        List<Role> $roles = (List<Role>) getRoles();
        result = result * 59 + (($roles == null) ? 43 : $roles.hashCode());
        Object $address = getAddress();
        result = result * 59 + (($address == null) ? 43 : $address.hashCode());
        Object $cart = getCart();
        return result * 59 + (($cart == null) ? 43 : $cart.hashCode());
    }

    @Generated
    @Override
    public String toString() {
        return "UserDTO(userId=" + getUserId() + ", firstName=" + getFirstName() + ", lastName=" + getLastName()
                + ", mobileNumber=" + getMobileNumber() + ", email=" + getEmail() + ", password=" + getPassword()
                + ", roles=" + String.valueOf(getRoles()) + ", address=" + String.valueOf(getAddress()) + ", cart="
                + String.valueOf(getCart()) + ")";
    }

    @Generated
    public UserDTO() {
        this.roles = new HashSet<>();
    }

    @Generated
    public UserDTO(Long userId, String firstName, String lastName, String mobileNumber, String email, String password,
            Set<Role> roles, AddressDTO address, CartDTO cart) {
        this.roles = new HashSet<>();
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.password = password;
        this.roles = roles;
        this.address = address;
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
    public AddressDTO getAddress() {
        return this.address;
    }

    @Generated
    public CartDTO getCart() {
        return this.cart;
    }
}
