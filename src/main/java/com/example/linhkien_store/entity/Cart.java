package com.example.linhkien_store.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

@Entity
@Table(name = "carts")
public class Cart {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long cartId;
  
  @OneToOne
  @JoinColumn(name = "user_id")
  private User user;
  
  @OneToMany(mappedBy = "cart", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, orphanRemoval = true)
  private List<CartItem> cartItems;
  
  private Double totalPrice;
  
  @Generated
  public void setCartId(Long cartId) {
    this.cartId = cartId;
  }
  
  @Generated
  public void setUser(User user) {
    this.user = user;
  }
  
  @Generated
  public void setCartItems(List<CartItem> cartItems) {
    this.cartItems = cartItems;
  }
  
  @Generated
  public void setTotalPrice(Double totalPrice) {
    this.totalPrice = totalPrice;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.entity.Cart))
      return false; 
    com.example.linhkien_store.entity.Cart other = (com.example.linhkien_store.entity.Cart)o;
    if (!other.canEqual(this))
      return false; 
    Object this$cartId = getCartId(), other$cartId = other.getCartId();
    if ((this$cartId == null) ? (other$cartId != null) : !this$cartId.equals(other$cartId))
      return false; 
    Object this$totalPrice = getTotalPrice(), other$totalPrice = other.getTotalPrice();
    if ((this$totalPrice == null) ? (other$totalPrice != null) : !this$totalPrice.equals(other$totalPrice))
      return false; 
    Object this$user = getUser(), other$user = other.getUser();
    if ((this$user == null) ? (other$user != null) : !this$user.equals(other$user))
      return false; 
    List<CartItem> this$cartItems = (List<CartItem>)getCartItems(), other$cartItems = (List<CartItem>)other.getCartItems();
    return !((this$cartItems == null) ? (other$cartItems != null) : !this$cartItems.equals(other$cartItems));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.entity.Cart;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $cartId = getCartId();
    result = result * 59 + (($cartId == null) ? 43 : $cartId.hashCode());
    Object $totalPrice = getTotalPrice();
    result = result * 59 + (($totalPrice == null) ? 43 : $totalPrice.hashCode());
    Object $user = getUser();
    result = result * 59 + (($user == null) ? 43 : $user.hashCode());
    List<CartItem> $cartItems = (List<CartItem>)getCartItems();
    return result * 59 + (($cartItems == null) ? 43 : $cartItems.hashCode());
  }
  
  @Generated
  public String toString() {
    return "Cart(cartId=" + getCartId() + ", user=" + String.valueOf(getUser()) + ", cartItems=" + String.valueOf(getCartItems()) + ", totalPrice=" + getTotalPrice() + ")";
  }
  
  @Generated
  public Cart() {
    this.cartItems = new ArrayList<>();
    this.totalPrice = Double.valueOf(0.0D);
  }
  
  @Generated
  public Cart(Long cartId, User user, List<CartItem> cartItems, Double totalPrice) {
    this.cartItems = new ArrayList<>();
    this.totalPrice = Double.valueOf(0.0D);
    this.cartId = cartId;
    this.user = user;
    this.cartItems = cartItems;
    this.totalPrice = totalPrice;
  }
  
  @Generated
  public Long getCartId() {
    return this.cartId;
  }
  
  @Generated
  public User getUser() {
    return this.user;
  }
  
  @Generated
  public List<CartItem> getCartItems() {
    return this.cartItems;
  }
  
  @Generated
  public Double getTotalPrice() {
    return this.totalPrice;
  }
}
