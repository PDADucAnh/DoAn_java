package com.example.linhkien_store.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Generated;

@Entity
@Table(name = "payments")
public class Payment {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long paymentId;
  
  @OneToOne(mappedBy = "payment", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private Order order;
  
  @NotBlank
  @Size(min = 4, message = "Payment method must contain atleast 4 characters")
  private String paymentMethod;
  
  @Generated
  public void setPaymentId(Long paymentId) {
    this.paymentId = paymentId;
  }
  
  @Generated
  public void setOrder(Order order) {
    this.order = order;
  }
  
  @Generated
  public void setPaymentMethod(String paymentMethod) {
    this.paymentMethod = paymentMethod;
  }
  
  @Generated
  @Override
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.entity.Payment))
      return false; 
    com.example.linhkien_store.entity.Payment other = (com.example.linhkien_store.entity.Payment)o;
    if (!other.canEqual(this))
      return false; 
    Object this$paymentId = getPaymentId(), other$paymentId = other.getPaymentId();
    if ((this$paymentId == null) ? (other$paymentId != null) : !this$paymentId.equals(other$paymentId))
      return false; 
    Object this$order = getOrder(), other$order = other.getOrder();
    if ((this$order == null) ? (other$order != null) : !this$order.equals(other$order))
      return false; 
    Object this$paymentMethod = getPaymentMethod(), other$paymentMethod = other.getPaymentMethod();
    return !((this$paymentMethod == null) ? (other$paymentMethod != null) : !this$paymentMethod.equals(other$paymentMethod));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.entity.Payment;
  }
  
  @Generated
  @Override
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $paymentId = getPaymentId();
    result = result * 59 + (($paymentId == null) ? 43 : $paymentId.hashCode());
    Object $order = getOrder();
    result = result * 59 + (($order == null) ? 43 : $order.hashCode());
    Object $paymentMethod = getPaymentMethod();
    return result * 59 + (($paymentMethod == null) ? 43 : $paymentMethod.hashCode());
  }
  
  @Generated
  @Override
  public String toString() {
    return "Payment(paymentId=" + getPaymentId() + ", order=" + String.valueOf(getOrder()) + ", paymentMethod=" + getPaymentMethod() + ")";
  }
  
  @Generated
  public Payment(Long paymentId, Order order, String paymentMethod) {
    this.paymentId = paymentId;
    this.order = order;
    this.paymentMethod = paymentMethod;
  }
  
  @Generated
  public Payment() {}
  
  @Generated
  public Long getPaymentId() {
    return this.paymentId;
  }
  
  @Generated
  public Order getOrder() {
    return this.order;
  }
  
  @Generated
  public String getPaymentMethod() {
    return this.paymentMethod;
  }
}
