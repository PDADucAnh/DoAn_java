package com.example.linhkien_store.payloads;

import com.example.linhkien_store.payloads.ProductDTO;
import lombok.Generated;

public class OrderItemDTO {
  private Long orderItemId;
  
  private ProductDTO product;
  
  private Integer quantity;
  
  private double discount;
  
  private double orderedProductPrice;
  
  @Generated
  public void setOrderItemId(Long orderItemId) {
    this.orderItemId = orderItemId;
  }
  
  @Generated
  public void setProduct(ProductDTO product) {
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
  public void setOrderedProductPrice(double orderedProductPrice) {
    this.orderedProductPrice = orderedProductPrice;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.payloads.OrderItemDTO))
      return false; 
    com.example.linhkien_store.payloads.OrderItemDTO other = (com.example.linhkien_store.payloads.OrderItemDTO)o;
    if (!other.canEqual(this))
      return false; 
    if (Double.compare(getDiscount(), other.getDiscount()) != 0)
      return false; 
    if (Double.compare(getOrderedProductPrice(), other.getOrderedProductPrice()) != 0)
      return false; 
    Object this$orderItemId = getOrderItemId(), other$orderItemId = other.getOrderItemId();
    if ((this$orderItemId == null) ? (other$orderItemId != null) : !this$orderItemId.equals(other$orderItemId))
      return false; 
    Object this$quantity = getQuantity(), other$quantity = other.getQuantity();
    if ((this$quantity == null) ? (other$quantity != null) : !this$quantity.equals(other$quantity))
      return false; 
    Object this$product = getProduct(), other$product = other.getProduct();
    return !((this$product == null) ? (other$product != null) : !this$product.equals(other$product));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.payloads.OrderItemDTO;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    long $discount = Double.doubleToLongBits(getDiscount());
    result = result * 59 + (int)($discount >>> 32L ^ $discount);
    long $orderedProductPrice = Double.doubleToLongBits(getOrderedProductPrice());
    result = result * 59 + (int)($orderedProductPrice >>> 32L ^ $orderedProductPrice);
    Object $orderItemId = getOrderItemId();
    result = result * 59 + (($orderItemId == null) ? 43 : $orderItemId.hashCode());
    Object $quantity = getQuantity();
    result = result * 59 + (($quantity == null) ? 43 : $quantity.hashCode());
    Object $product = getProduct();
    return result * 59 + (($product == null) ? 43 : $product.hashCode());
  }
  
  @Generated
  public String toString() {
    return "OrderItemDTO(orderItemId=" + getOrderItemId() + ", product=" + String.valueOf(getProduct()) + ", quantity=" + getQuantity() + ", discount=" + getDiscount() + ", orderedProductPrice=" + getOrderedProductPrice() + ")";
  }
  
  @Generated
  public OrderItemDTO() {}
  
  @Generated
  public OrderItemDTO(Long orderItemId, ProductDTO product, Integer quantity, double discount, double orderedProductPrice) {
    this.orderItemId = orderItemId;
    this.product = product;
    this.quantity = quantity;
    this.discount = discount;
    this.orderedProductPrice = orderedProductPrice;
  }
  
  @Generated
  public Long getOrderItemId() {
    return this.orderItemId;
  }
  
  @Generated
  public ProductDTO getProduct() {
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
  public double getOrderedProductPrice() {
    return this.orderedProductPrice;
  }
}
