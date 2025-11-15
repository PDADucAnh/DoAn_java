package com.example.linhkien_store.payloads;

import com.example.linhkien_store.payloads.OrderItemDTO;
import com.example.linhkien_store.payloads.PaymentDTO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class OrderDTO {
  private Long orderId;
  
  private String email;
  
  private List<OrderItemDTO> orderItems;
  
  private LocalDate orderDate;
  
  private PaymentDTO payment;
  
  private Double totalAmount;
  
  private String orderStatus;
  
  @Generated
  public void setOrderId(Long orderId) {
    this.orderId = orderId;
  }
  
  @Generated
  public void setEmail(String email) {
    this.email = email;
  }
  
  @Generated
  public void setOrderItems(List<OrderItemDTO> orderItems) {
    this.orderItems = orderItems;
  }
  
  @Generated
  public void setOrderDate(LocalDate orderDate) {
    this.orderDate = orderDate;
  }
  
  @Generated
  public void setPayment(PaymentDTO payment) {
    this.payment = payment;
  }
  
  @Generated
  public void setTotalAmount(Double totalAmount) {
    this.totalAmount = totalAmount;
  }
  
  @Generated
  public void setOrderStatus(String orderStatus) {
    this.orderStatus = orderStatus;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.payloads.OrderDTO))
      return false; 
    com.example.linhkien_store.payloads.OrderDTO other = (com.example.linhkien_store.payloads.OrderDTO)o;
    if (!other.canEqual(this))
      return false; 
    Object this$orderId = getOrderId(), other$orderId = other.getOrderId();
    if ((this$orderId == null) ? (other$orderId != null) : !this$orderId.equals(other$orderId))
      return false; 
    Object this$totalAmount = getTotalAmount(), other$totalAmount = other.getTotalAmount();
    if ((this$totalAmount == null) ? (other$totalAmount != null) : !this$totalAmount.equals(other$totalAmount))
      return false; 
    Object this$email = getEmail(), other$email = other.getEmail();
    if ((this$email == null) ? (other$email != null) : !this$email.equals(other$email))
      return false; 
    List<OrderItemDTO> this$orderItems = (List<OrderItemDTO>)getOrderItems(), other$orderItems = (List<OrderItemDTO>)other.getOrderItems();
    if ((this$orderItems == null) ? (other$orderItems != null) : !this$orderItems.equals(other$orderItems))
      return false; 
    Object this$orderDate = getOrderDate(), other$orderDate = other.getOrderDate();
    if ((this$orderDate == null) ? (other$orderDate != null) : !this$orderDate.equals(other$orderDate))
      return false; 
    Object this$payment = getPayment(), other$payment = other.getPayment();
    if ((this$payment == null) ? (other$payment != null) : !this$payment.equals(other$payment))
      return false; 
    Object this$orderStatus = getOrderStatus(), other$orderStatus = other.getOrderStatus();
    return !((this$orderStatus == null) ? (other$orderStatus != null) : !this$orderStatus.equals(other$orderStatus));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.payloads.OrderDTO;
  }
  
  @Generated
  @Override
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $orderId = getOrderId();
    result = result * 59 + (($orderId == null) ? 43 : $orderId.hashCode());
    Object $totalAmount = getTotalAmount();
    result = result * 59 + (($totalAmount == null) ? 43 : $totalAmount.hashCode());
    Object $email = getEmail();
    result = result * 59 + (($email == null) ? 43 : $email.hashCode());
    List<OrderItemDTO> $orderItems = (List<OrderItemDTO>)getOrderItems();
    result = result * 59 + (($orderItems == null) ? 43 : $orderItems.hashCode());
    Object $orderDate = getOrderDate();
    result = result * 59 + (($orderDate == null) ? 43 : $orderDate.hashCode());
    Object $payment = getPayment();
    result = result * 59 + (($payment == null) ? 43 : $payment.hashCode());
    Object $orderStatus = getOrderStatus();
    return result * 59 + (($orderStatus == null) ? 43 : $orderStatus.hashCode());
  }
  
  @Generated
  public String toString() {
    return "OrderDTO(orderId=" + getOrderId() + ", email=" + getEmail() + ", orderItems=" + String.valueOf(getOrderItems()) + ", orderDate=" + String.valueOf(getOrderDate()) + ", payment=" + String.valueOf(getPayment()) + ", totalAmount=" + getTotalAmount() + ", orderStatus=" + getOrderStatus() + ")";
  }
  
  @Generated
  public OrderDTO() {
    this.orderItems = new ArrayList<>();
  }
  
  @Generated
  public OrderDTO(Long orderId, String email, List<OrderItemDTO> orderItems, LocalDate orderDate, PaymentDTO payment, Double totalAmount, String orderStatus) {
    this.orderItems = new ArrayList<>();
    this.orderId = orderId;
    this.email = email;
    this.orderItems = orderItems;
    this.orderDate = orderDate;
    this.payment = payment;
    this.totalAmount = totalAmount;
    this.orderStatus = orderStatus;
  }
  
  @Generated
  public Long getOrderId() {
    return this.orderId;
  }
  
  @Generated
  public String getEmail() {
    return this.email;
  }
  
  @Generated
  public List<OrderItemDTO> getOrderItems() {
    return this.orderItems;
  }
  
  @Generated
  public LocalDate getOrderDate() {
    return this.orderDate;
  }
  
  @Generated
  public PaymentDTO getPayment() {
    return this.payment;
  }
  
  @Generated
  public Double getTotalAmount() {
    return this.totalAmount;
  }
  
  @Generated
  public String getOrderStatus() {
    return this.orderStatus;
  }
}
