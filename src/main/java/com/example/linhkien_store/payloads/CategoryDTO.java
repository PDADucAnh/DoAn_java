package com.example.linhkien_store.payloads;

import lombok.Generated;

public class CategoryDTO {
  private Long categoryId;
  
  private String categoryName;
  
  @Generated
  public void setCategoryId(Long categoryId) {
    this.categoryId = categoryId;
  }
  
  @Generated
  public void setCategoryName(String categoryName) {
    this.categoryName = categoryName;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.payloads.CategoryDTO))
      return false; 
    com.example.linhkien_store.payloads.CategoryDTO other = (com.example.linhkien_store.payloads.CategoryDTO)o;
    if (!other.canEqual(this))
      return false; 
    Object this$categoryId = getCategoryId(), other$categoryId = other.getCategoryId();
    if ((this$categoryId == null) ? (other$categoryId != null) : !this$categoryId.equals(other$categoryId))
      return false; 
    Object this$categoryName = getCategoryName(), other$categoryName = other.getCategoryName();
    return !((this$categoryName == null) ? (other$categoryName != null) : !this$categoryName.equals(other$categoryName));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.payloads.CategoryDTO;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $categoryId = getCategoryId();
    result = result * 59 + (($categoryId == null) ? 43 : $categoryId.hashCode());
    Object $categoryName = getCategoryName();
    return result * 59 + (($categoryName == null) ? 43 : $categoryName.hashCode());
  }
  
  @Generated
  public String toString() {
    return "CategoryDTO(categoryId=" + getCategoryId() + ", categoryName=" + getCategoryName() + ")";
  }
  
  @Generated
  public CategoryDTO() {}
  
  @Generated
  public CategoryDTO(Long categoryId, String categoryName) {
    this.categoryId = categoryId;
    this.categoryName = categoryName;
  }
  
  @Generated
  public Long getCategoryId() {
    return this.categoryId;
  }
  
  @Generated
  public String getCategoryName() {
    return this.categoryName;
  }
}
