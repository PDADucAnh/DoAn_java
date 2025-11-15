package com.example.linhkien_store.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

@Entity
@Table(name = "products")
public class Product {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long productId;
  
  @NotBlank
  @Size(min = 3, message = "Product name must contain atleast 3 characters")
  private String productName;
  
  private String image;
  
  @NotBlank
  @Size(min = 3, message = "Product description must contain atleast 3 characters")
  private String description;
  
  private Integer quantity;
  
  private double price;
  
  private double discount;
  
  private double specialPrice;
  
  @ManyToOne
  @JoinColumn(name = "category_id")
  private Category category;
  
  @OneToMany(mappedBy = "product", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.EAGER)
  private List<CartItem> products;
  
  @OneToMany(mappedBy = "product", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<OrderItem> orderItems;
  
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
  public void setCategory(Category category) {
    this.category = category;
  }
  
  @Generated
  public void setProducts(List<CartItem> products) {
    this.products = products;
  }
  
  @Generated
  public void setOrderItems(List<OrderItem> orderItems) {
    this.orderItems = orderItems;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.entity.Product))
      return false; 
    com.example.linhkien_store.entity.Product other = (com.example.linhkien_store.entity.Product)o;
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
    if ((this$category == null) ? (other$category != null) : !this$category.equals(other$category))
      return false; 
    List<CartItem> this$products = (List<CartItem>)getProducts(), other$products = (List<CartItem>)other.getProducts();
    if ((this$products == null) ? (other$products != null) : !this$products.equals(other$products))
      return false; 
    List<OrderItem> this$orderItems = (List<OrderItem>)getOrderItems(), other$orderItems = (List<OrderItem>)other.getOrderItems();
    return !((this$orderItems == null) ? (other$orderItems != null) : !this$orderItems.equals(other$orderItems));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.entity.Product;
  }
  
  @Generated
  @Override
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
    result = result * 59 + (($category == null) ? 43 : $category.hashCode());
    List<CartItem> $products = (List<CartItem>)getProducts();
    result = result * 59 + (($products == null) ? 43 : $products.hashCode());
    List<OrderItem> $orderItems = (List<OrderItem>)getOrderItems();
    return result * 59 + (($orderItems == null) ? 43 : $orderItems.hashCode());
  }
  
  @Generated
  public String toString() {
    return "Product(productId=" + getProductId() + ", productName=" + getProductName() + ", image=" + getImage() + ", description=" + getDescription() + ", quantity=" + getQuantity() + ", price=" + getPrice() + ", discount=" + getDiscount() + ", specialPrice=" + getSpecialPrice() + ", category=" + String.valueOf(getCategory()) + ", products=" + String.valueOf(getProducts()) + ", orderItems=" + String.valueOf(getOrderItems()) + ")";
  }
  
  @Generated
  public Product() {
    this.products = new ArrayList<>();
    this.orderItems = new ArrayList<>();
  }
  
  @Generated
  public Product(Long productId, String productName, String image, String description, Integer quantity, double price, double discount, double specialPrice, Category category, List<CartItem> products, List<OrderItem> orderItems) {
    this.products = new ArrayList<>();
    this.orderItems = new ArrayList<>();
    this.productId = productId;
    this.productName = productName;
    this.image = image;
    this.description = description;
    this.quantity = quantity;
    this.price = price;
    this.discount = discount;
    this.specialPrice = specialPrice;
    this.category = category;
    this.products = products;
    this.orderItems = orderItems;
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
  public Category getCategory() {
    return this.category;
  }
  
  @Generated
  public List<CartItem> getProducts() {
    return this.products;
  }
  
  @Generated
  public List<OrderItem> getOrderItems() {
    return this.orderItems;
  }
}
