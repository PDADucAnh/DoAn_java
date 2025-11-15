package com.example.linhkien_store.payloads;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class CartDTO {
  private Long cartId;
  
  private Double totalPrice;
  
  private List<ProductDTO> products;
  
  @Generated
  public void setCartId(Long cartId) {
    this.cartId = cartId;
  }
  
  @Generated
  public void setTotalPrice(Double totalPrice) {
    this.totalPrice = totalPrice;
  }
  
  @Generated
  public void setProducts(List<ProductDTO> products) {
    this.products = products;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.payloads.CartDTO))
      return false; 
    com.example.linhkien_store.payloads.CartDTO other = (com.example.linhkien_store.payloads.CartDTO)o;
    if (!other.canEqual(this))
      return false; 
    Object this$cartId = getCartId(), other$cartId = other.getCartId();
    if ((this$cartId == null) ? (other$cartId != null) : !this$cartId.equals(other$cartId))
      return false; 
    Object this$totalPrice = getTotalPrice(), other$totalPrice = other.getTotalPrice();
    if ((this$totalPrice == null) ? (other$totalPrice != null) : !this$totalPrice.equals(other$totalPrice))
      return false; 
    List<ProductDTO> this$products = (List<ProductDTO>)getProducts(), other$products = (List<ProductDTO>)other.getProducts();
    return !((this$products == null) ? (other$products != null) : !this$products.equals(other$products));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.payloads.CartDTO;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $cartId = getCartId();
    result = result * 59 + (($cartId == null) ? 43 : $cartId.hashCode());
    Object $totalPrice = getTotalPrice();
    result = result * 59 + (($totalPrice == null) ? 43 : $totalPrice.hashCode());
    List<ProductDTO> $products = (List<ProductDTO>)getProducts();
    return result * 59 + (($products == null) ? 43 : $products.hashCode());
  }
  
  @Generated
  public String toString() {
    return "CartDTO(cartId=" + getCartId() + ", totalPrice=" + getTotalPrice() + ", products=" + String.valueOf(getProducts()) + ")";
  }
  
  @Generated
  public CartDTO() {
    this.totalPrice = Double.valueOf(0.0D);
    this.products = new ArrayList<>();
  }
  
  @Generated
  public CartDTO(Long cartId, Double totalPrice, List<ProductDTO> products) {
    this.totalPrice = Double.valueOf(0.0D);
    this.products = new ArrayList<>();
    this.cartId = cartId;
    this.totalPrice = totalPrice;
    this.products = products;
  }
  
  @Generated
  public Long getCartId() {
    return this.cartId;
  }
  
  @Generated
  public Double getTotalPrice() {
    return this.totalPrice;
  }
  
  @Generated
  public List<ProductDTO> getProducts() {
    return this.products;
  }
}
