package com.example.linhkien_store.exceptions;

public class ResourceNotFoundException extends RuntimeException {
  private static final long serialVersionUID = 1L;
  
  String resourceName;
  
  String field;
  
  String fieldName;
  
  Long fieldId;
  
  public ResourceNotFoundException(String user_not_found) {}
  
  public ResourceNotFoundException(String resourceName, String field, String fieldName) {
    super("%s not found with %s: %s".formatted(new Object[] { resourceName, field, fieldName }));
    this.resourceName = resourceName;
    this.field = field;
    this.fieldName = fieldName;
  }
  
  public ResourceNotFoundException(String resourceName, String field, Long fieldId) {
    super("%s not found with %s: %d".formatted(new Object[] { resourceName, field, fieldId }));
    this.resourceName = resourceName;
    this.field = field;
    this.fieldId = fieldId;
  }
}
