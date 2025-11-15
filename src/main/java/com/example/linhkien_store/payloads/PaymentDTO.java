package com.example.linhkien_store.payloads;

import lombok.Generated;

public class PaymentDTO {
  private Long paymentId;
  
  private String paymentMethod;
  
  @Generated
  public void setPaymentId(Long paymentId) {
    this.paymentId = paymentId;
  }
  
  @Generated
  public void setPaymentMethod(String paymentMethod) {
    this.paymentMethod = paymentMethod;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.payloads.PaymentDTO))
      return false; 
    com.example.linhkien_store.payloads.PaymentDTO other = (com.example.linhkien_store.payloads.PaymentDTO)o;
    if (!other.canEqual(this))
      return false; 
    Object this$paymentId = getPaymentId(), other$paymentId = other.getPaymentId();
    if ((this$paymentId == null) ? (other$paymentId != null) : !this$paymentId.equals(other$paymentId))
      return false; 
    Object this$paymentMethod = getPaymentMethod(), other$paymentMethod = other.getPaymentMethod();
    return !((this$paymentMethod == null) ? (other$paymentMethod != null) : !this$paymentMethod.equals(other$paymentMethod));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.payloads.PaymentDTO;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $paymentId = getPaymentId();
    result = result * 59 + (($paymentId == null) ? 43 : $paymentId.hashCode());
    Object $paymentMethod = getPaymentMethod();
    return result * 59 + (($paymentMethod == null) ? 43 : $paymentMethod.hashCode());
  }
  
  @Generated
  public String toString() {
    return "PaymentDTO(paymentId=" + getPaymentId() + ", paymentMethod=" + getPaymentMethod() + ")";
  }
  
  @Generated
  public PaymentDTO() {}
  
  @Generated
  public PaymentDTO(Long paymentId, String paymentMethod) {
    this.paymentId = paymentId;
    this.paymentMethod = paymentMethod;
  }
  
  @Generated
  public Long getPaymentId() {
    return this.paymentId;
  }
  
  @Generated
  public String getPaymentMethod() {
    return this.paymentMethod;
  }
}
