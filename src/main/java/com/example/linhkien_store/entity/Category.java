package com.example.linhkien_store.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.Generated;

@Entity
@Table(name = "categories")
public class Category {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long categoryId;
  
  @NotBlank
  @Size(min = 3, message = "Category name must contain atleast 3 characters")
  private String categoryName;
  
  @OneToMany(mappedBy = "category", cascade = {CascadeType.ALL})
  private List<Product> products;
  
  @Generated
  public void setCategoryId(Long categoryId) {
    this.categoryId = categoryId;
  }
  
  @Generated
  public void setCategoryName(String categoryName) {
    this.categoryName = categoryName;
  }
  
  @Generated
  public void setProducts(List<Product> products) {
    this.products = products;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.entity.Category))
      return false; 
    com.example.linhkien_store.entity.Category other = (com.example.linhkien_store.entity.Category)o;
    if (!other.canEqual(this))
      return false; 
    Object this$categoryId = getCategoryId(), other$categoryId = other.getCategoryId();
    if ((this$categoryId == null) ? (other$categoryId != null) : !this$categoryId.equals(other$categoryId))
      return false; 
    Object this$categoryName = getCategoryName(), other$categoryName = other.getCategoryName();
    if ((this$categoryName == null) ? (other$categoryName != null) : !this$categoryName.equals(other$categoryName))
      return false; 
    List<Product> this$products = (List<Product>)getProducts(), other$products = (List<Product>)other.getProducts();
    return !((this$products == null) ? (other$products != null) : !this$products.equals(other$products));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.entity.Category;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $categoryId = getCategoryId();
    result = result * 59 + (($categoryId == null) ? 43 : $categoryId.hashCode());
    Object $categoryName = getCategoryName();
    result = result * 59 + (($categoryName == null) ? 43 : $categoryName.hashCode());
    List<Product> $products = (List<Product>)getProducts();
    return result * 59 + (($products == null) ? 43 : $products.hashCode());
  }
  
  @Generated
  public String toString() {
    return "Category(categoryId=" + getCategoryId() + ", categoryName=" + getCategoryName() + ", products=" + String.valueOf(getProducts()) + ")";
  }
  
  @Generated
  public Category() {}
  
  @Generated
  public Category(Long categoryId, String categoryName, List<Product> products) {
    this.categoryId = categoryId;
    this.categoryName = categoryName;
    this.products = products;
  }
  
  @Generated
  public Long getCategoryId() {
    return this.categoryId;
  }
  
  @Generated
  public String getCategoryName() {
    return this.categoryName;
  }
  
  @Generated
  public List<Product> getProducts() {
    return this.products;
  }
}
