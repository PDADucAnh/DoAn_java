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
@Table(name = "order_items")
public class OrderItem {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long orderItemId;
  
  @ManyToOne
  @JoinColumn(name = "product_id")
  private Product product;
  
  @ManyToOne
  @JoinColumn(name = "order_id")
  private Order order;
  
  private Integer quantity;
  
  private double discount;
  
  private double orderedProductPrice;
  
  @Generated
  public void setOrderItemId(Long orderItemId) {
    this.orderItemId = orderItemId;
  }
  
  @Generated
  public void setProduct(Product product) {
    this.product = product;
  }
  
  @Generated
  public void setOrder(Order order) {
    this.order = order;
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
    if (!(o instanceof com.example.linhkien_store.entity.OrderItem))
      return false; 
    com.example.linhkien_store.entity.OrderItem other = (com.example.linhkien_store.entity.OrderItem)o;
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
    if ((this$product == null) ? (other$product != null) : !this$product.equals(other$product))
      return false; 
    Object this$order = getOrder(), other$order = other.getOrder();
    return !((this$order == null) ? (other$order != null) : !this$order.equals(other$order));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.entity.OrderItem;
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
    result = result * 59 + (($product == null) ? 43 : $product.hashCode());
    Object $order = getOrder();
    return result * 59 + (($order == null) ? 43 : $order.hashCode());
  }
  
  @Generated
  public String toString() {
    return "OrderItem(orderItemId=" + getOrderItemId() + ", product=" + String.valueOf(getProduct()) + ", order=" + String.valueOf(getOrder()) + ", quantity=" + getQuantity() + ", discount=" + getDiscount() + ", orderedProductPrice=" + getOrderedProductPrice() + ")";
  }
  
  @Generated
  public OrderItem(Long orderItemId, Product product, Order order, Integer quantity, double discount, double orderedProductPrice) {
    this.orderItemId = orderItemId;
    this.product = product;
    this.order = order;
    this.quantity = quantity;
    this.discount = discount;
    this.orderedProductPrice = orderedProductPrice;
  }
  
  @Generated
  public OrderItem() {}
  
  @Generated
  public Long getOrderItemId() {
    return this.orderItemId;
  }
  
  @Generated
  public Product getProduct() {
    return this.product;
  }
  
  @Generated
  public Order getOrder() {
    return this.order;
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
