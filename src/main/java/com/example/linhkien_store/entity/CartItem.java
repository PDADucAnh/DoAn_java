package com.example.linhkien_store.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Generated;

@Entity
@Table(name = "cart_items")
public class CartItem {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long cartItemId;
  
  @ManyToOne
  @JoinColumn(name = "cart_id")
  private Cart cart;
  
  @ManyToOne
  @JoinColumn(name = "product_id")
  private Product product;
  
  private Integer quantity;
  
  private double discount;
  
  private double productPrice;
  
  @Generated
  public void setCartItemId(Long cartItemId) {
    this.cartItemId = cartItemId;
  }
  
  @Generated
  public void setCart(Cart cart) {
    this.cart = cart;
  }
  
  @Generated
  public void setProduct(Product product) {
    this.product = product;
  }
  
  @Generated
  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }
  
  @Generated
  public void setDiscount(double discount) {
    this.discount = discount;
  }
  
  @Generated
  public void setProductPrice(double productPrice) {
    this.productPrice = productPrice;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.entity.CartItem))
      return false; 
    com.example.linhkien_store.entity.CartItem other = (com.example.linhkien_store.entity.CartItem)o;
    if (!other.canEqual(this))
      return false; 
    if (Double.compare(getDiscount(), other.getDiscount()) != 0)
      return false; 
    if (Double.compare(getProductPrice(), other.getProductPrice()) != 0)
      return false; 
    Object this$cartItemId = getCartItemId(), other$cartItemId = other.getCartItemId();
    if ((this$cartItemId == null) ? (other$cartItemId != null) : !this$cartItemId.equals(other$cartItemId))
      return false; 
    Object this$quantity = getQuantity(), other$quantity = other.getQuantity();
    if ((this$quantity == null) ? (other$quantity != null) : !this$quantity.equals(other$quantity))
      return false; 
    Object this$cart = getCart(), other$cart = other.getCart();
    if ((this$cart == null) ? (other$cart != null) : !this$cart.equals(other$cart))
      return false; 
    Object this$product = getProduct(), other$product = other.getProduct();
    return !((this$product == null) ? (other$product != null) : !this$product.equals(other$product));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.entity.CartItem;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    long $discount = Double.doubleToLongBits(getDiscount());
    result = result * 59 + (int)($discount >>> 32L ^ $discount);
    long $productPrice = Double.doubleToLongBits(getProductPrice());
    result = result * 59 + (int)($productPrice >>> 32L ^ $productPrice);
    Object $cartItemId = getCartItemId();
    result = result * 59 + (($cartItemId == null) ? 43 : $cartItemId.hashCode());
    Object $quantity = getQuantity();
    result = result * 59 + (($quantity == null) ? 43 : $quantity.hashCode());
    Object $cart = getCart();
    result = result * 59 + (($cart == null) ? 43 : $cart.hashCode());
    Object $product = getProduct();
    return result * 59 + (($product == null) ? 43 : $product.hashCode());
  }
  
  @Generated
  public String toString() {
    return "CartItem(cartItemId=" + getCartItemId() + ", cart=" + String.valueOf(getCart()) + ", product=" + String.valueOf(getProduct()) + ", quantity=" + getQuantity() + ", discount=" + getDiscount() + ", productPrice=" + getProductPrice() + ")";
  }
  
  @Generated
  public CartItem() {}
  
  @Generated
  public CartItem(Long cartItemId, Cart cart, Product product, Integer quantity, double discount, double productPrice) {
    this.cartItemId = cartItemId;
    this.cart = cart;
    this.product = product;
    this.quantity = quantity;
    this.discount = discount;
    this.productPrice = productPrice;
  }
  
  @Generated
  public Long getCartItemId() {
    return this.cartItemId;
  }
  
  @Generated
  public Cart getCart() {
    return this.cart;
  }
  
  @Generated
  public Product getProduct() {
    return this.product;
  }
  
  @Generated
  public Integer getQuantity() {
    return this.quantity;
  }
  
  @Generated
  public double getDiscount() {
    return this.discount;
  }
  
  @Generated
  public double getProductPrice() {
    return this.productPrice;
  }
}
