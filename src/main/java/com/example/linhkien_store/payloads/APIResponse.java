package com.example.linhkien_store.payloads;

import lombok.Generated;

public class APIResponse {
  private String message;
  
  private boolean status;
  
  @Generated
  public void setMessage(String message) {
    this.message = message;
  }
  
  @Generated
  public void setStatus(boolean status) {
    this.status = status;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.payloads.APIResponse))
      return false; 
    com.example.linhkien_store.payloads.APIResponse other = (com.example.linhkien_store.payloads.APIResponse)o;
    if (!other.canEqual(this))
      return false; 
    if (isStatus() != other.isStatus())
      return false; 
    Object this$message = getMessage(), other$message = other.getMessage();
    return !((this$message == null) ? (other$message != null) : !this$message.equals(other$message));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.payloads.APIResponse;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    result = result * 59 + (isStatus() ? 79 : 97);
    Object $message = getMessage();
    return result * 59 + (($message == null) ? 43 : $message.hashCode());
  }
  
  @Generated
  public String toString() {
    return "APIResponse(message=" + getMessage() + ", status=" + isStatus() + ")";
  }
  
  @Generated
  public APIResponse() {}
  
  @Generated
  public APIResponse(String message, boolean status) {
    this.message = message;
    this.status = status;
  }
  
  @Generated
  public String getMessage() {
    return this.message;
  }
  
  @Generated
  public boolean isStatus() {
    return this.status;
  }
}
