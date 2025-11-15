package com.example.linhkien_store.payloads;

import com.example.linhkien_store.payloads.CategoryDTO;
import lombok.Generated;

public class ProductDTO {
  private Long productId;
  
  private String productName;
  
  private String image;
  
  private String description;
  
  private Integer quantity;
  
  private double price;
  
  private double discount;
  
  private double specialPrice;
  
  private CategoryDTO category;
  
  @Generated
  public void setProductId(Long productId) {
    this.productId = productId;
  }
  
  @Generated
  public void setProductName(String productName) {
    this.productName = productName;
  }
  
  @Generated
  public void setImage(String image) {
    this.image = image;
  }
  
  @Generated
  public void setDescription(String description) {
    this.description = description;
  }
  
  @Generated
  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }
  
  @Generated
  public void setPrice(double price) {
    this.price = price;
  }
  
  @Generated
  public void setDiscount(double discount) {
    this.discount = discount;
  }
  
  @Generated
  public void setSpecialPrice(double specialPrice) {
    this.specialPrice = specialPrice;
  }
  
  @Generated
  public void setCategory(CategoryDTO category) {
    this.category = category;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.payloads.ProductDTO))
      return false; 
    com.example.linhkien_store.payloads.ProductDTO other = (com.example.linhkien_store.payloads.ProductDTO)o;
    if (!other.canEqual(this))
      return false; 
    if (Double.compare(getPrice(), other.getPrice()) != 0)
      return false; 
    if (Double.compare(getDiscount(), other.getDiscount()) != 0)
      return false; 
    if (Double.compare(getSpecialPrice(), other.getSpecialPrice()) != 0)
      return false; 
    Object this$productId = getProductId(), other$productId = other.getProductId();
    if ((this$productId == null) ? (other$productId != null) : !this$productId.equals(other$productId))
      return false; 
    Object this$quantity = getQuantity(), other$quantity = other.getQuantity();
    if ((this$quantity == null) ? (other$quantity != null) : !this$quantity.equals(other$quantity))
      return false; 
    Object this$productName = getProductName(), other$productName = other.getProductName();
    if ((this$productName == null) ? (other$productName != null) : !this$productName.equals(other$productName))
      return false; 
    Object this$image = getImage(), other$image = other.getImage();
    if ((this$image == null) ? (other$image != null) : !this$image.equals(other$image))
      return false; 
    Object this$description = getDescription(), other$description = other.getDescription();
    if ((this$description == null) ? (other$description != null) : !this$description.equals(other$description))
      return false; 
    Object this$category = getCategory(), other$category = other.getCategory();
    return !((this$category == null) ? (other$category != null) : !this$category.equals(other$category));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.payloads.ProductDTO;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    long $price = Double.doubleToLongBits(getPrice());
    result = result * 59 + (int)($price >>> 32L ^ $price);
    long $discount = Double.doubleToLongBits(getDiscount());
    result = result * 59 + (int)($discount >>> 32L ^ $discount);
    long $specialPrice = Double.doubleToLongBits(getSpecialPrice());
    result = result * 59 + (int)($specialPrice >>> 32L ^ $specialPrice);
    Object $productId = getProductId();
    result = result * 59 + (($productId == null) ? 43 : $productId.hashCode());
    Object $quantity = getQuantity();
    result = result * 59 + (($quantity == null) ? 43 : $quantity.hashCode());
    Object $productName = getProductName();
    result = result * 59 + (($productName == null) ? 43 : $productName.hashCode());
    Object $image = getImage();
    result = result * 59 + (($image == null) ? 43 : $image.hashCode());
    Object $description = getDescription();
    result = result * 59 + (($description == null) ? 43 : $description.hashCode());
    Object $category = getCategory();
    return result * 59 + (($category == null) ? 43 : $category.hashCode());
  }
  
  @Generated
  public String toString() {
    return "ProductDTO(productId=" + getProductId() + ", productName=" + getProductName() + ", image=" + getImage() + ", description=" + getDescription() + ", quantity=" + getQuantity() + ", price=" + getPrice() + ", discount=" + getDiscount() + ", specialPrice=" + getSpecialPrice() + ", category=" + String.valueOf(getCategory()) + ")";
  }
  
  @Generated
  public ProductDTO() {}
  
  @Generated
  public ProductDTO(Long productId, String productName, String image, String description, Integer quantity, double price, double discount, double specialPrice, CategoryDTO category) {
    this.productId = productId;
    this.productName = productName;
    this.image = image;
    this.description = description;
    this.quantity = quantity;
    this.price = price;
    this.discount = discount;
    this.specialPrice = specialPrice;
    this.category = category;
  }
  
  @Generated
  public Long getProductId() {
    return this.productId;
  }
  
  @Generated
  public String getProductName() {
    return this.productName;
  }
  
  @Generated
  public String getImage() {
    return this.image;
  }
  
  @Generated
  public String getDescription() {
    return this.description;
  }
  
  @Generated
  public Integer getQuantity() {
    return this.quantity;
  }
  
  @Generated
  public double getPrice() {
    return this.price;
  }
  
  @Generated
  public double getDiscount() {
    return this.discount;
  }
  
  @Generated
  public double getSpecialPrice() {
    return this.specialPrice;
  }
  
  @Generated
  public CategoryDTO getCategory() {
    return this.category;
  }
}
