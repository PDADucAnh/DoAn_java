package com.example.linhkien_store.service.impl;

import com.example.linhkien_store.entity.Cart;
import com.example.linhkien_store.entity.CartItem;
import com.example.linhkien_store.entity.Category;
import com.example.linhkien_store.entity.Product;
import com.example.linhkien_store.exceptions.APIException;
import com.example.linhkien_store.exceptions.ResourceNotFoundException;
import com.example.linhkien_store.payloads.CartDTO;
import com.example.linhkien_store.payloads.ProductDTO;
import com.example.linhkien_store.payloads.ProductResponse;
import com.example.linhkien_store.repository.CartRepo;
import com.example.linhkien_store.repository.CategoryRepo;
import com.example.linhkien_store.repository.ProductRepo;
import com.example.linhkien_store.service.CartService;
import com.example.linhkien_store.service.FileService;
import com.example.linhkien_store.service.ProductService;
import jakarta.transaction.Transactional;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Transactional
@Service
public class ProductServiceImpl implements ProductService {
  @Autowired
  private ProductRepo productRepo;
  
  @Autowired
  private CategoryRepo categoryRepo;
  
  @Autowired
  private CartRepo cartRepo;
  
  @Autowired
  private CartService cartService;
  
  @Autowired
  private FileService fileService;
  
  @Autowired
  private ModelMapper modelMapper;
  
  @Value("${project.image}")
  private String path;
  
  public ProductDTO addProduct(Long categoryId, Product product) {
    Category category = (Category)this.categoryRepo.findById(categoryId)
    .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));
    boolean isProductNotPresent = true;
    List<Product> products = category.getProducts();
    for (int i = 0; i < products.size(); i++) {
      if (((Product)products.get(i)).getProductName()
      .equals(product.getProductName()) && ((Product)products
        .get(i)).getDescription().equals(product.getDescription())) {
        isProductNotPresent = false;
        break;
      } 
    } 
    if (isProductNotPresent) {
      product.setImage("default.png");
      product.setCategory(category);
      double specialPrice = product.getPrice() - product.getDiscount() * 0.01D * product.getPrice();
      product.setSpecialPrice(specialPrice);
      Product savedProduct = (Product)this.productRepo.save(product);
      return (ProductDTO)this.modelMapper.map(savedProduct, ProductDTO.class);
    } 
    throw new APIException("Product already exists !!!");
  }
  
  public ProductResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
    Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc") ? Sort.by(new String[] { sortBy }).ascending() : Sort.by(new String[] { sortBy }).descending();
    PageRequest pageRequest = PageRequest.of(pageNumber.intValue(), pageSize.intValue(), sortByAndOrder);
    Page<Product> pageProducts = this.productRepo.findAll((Pageable)pageRequest);
    List<Product> products = pageProducts.getContent();
    List<ProductDTO> productDTOs = (List<ProductDTO>)products.stream().map(product -> (ProductDTO)this.modelMapper.map(product, ProductDTO.class)).collect(Collectors.toList());
    ProductResponse productResponse = new ProductResponse();
    productResponse.setContent(productDTOs);
    productResponse.setPageNumber(Integer.valueOf(pageProducts.getNumber()));
    productResponse.setPageSize(Integer.valueOf(pageProducts.getSize()));
    productResponse.setTotalElements(Long.valueOf(pageProducts.getTotalElements()));
    productResponse.setTotalPages(Integer.valueOf(pageProducts.getTotalPages()));
    productResponse.setLastPage(pageProducts.isLast());
    return productResponse;
  }
  
  public ProductDTO getProductById(Long productId) {
    Optional<Product> productOptional = this.productRepo.findById(productId);
    if (productOptional.isPresent()) {
      Product product = productOptional.get();
      return (ProductDTO)this.modelMapper.map(product, ProductDTO.class);
    } 
    throw new ResourceNotFoundException("Product", "productId", productId);
  }
  
  public ProductResponse searchByCategory(Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
    Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc") ? Sort.by(new String[] { sortBy }).ascending() : Sort.by(new String[] { sortBy }).descending();
    PageRequest pageRequest = PageRequest.of(pageNumber.intValue(), pageSize.intValue(), sortByAndOrder);
    Page<Product> pageProducts = this.productRepo.findByCategoryCategoryId(categoryId, (Pageable)pageRequest);
    List<Product> products = pageProducts.getContent();
    List<ProductDTO> productDTOs = (List<ProductDTO>)products.stream().map(p -> (ProductDTO)this.modelMapper.map(p, ProductDTO.class)).collect(Collectors.toList());
    ProductResponse productResponse = new ProductResponse();
    productResponse.setContent(productDTOs);
    productResponse.setPageNumber(Integer.valueOf(pageProducts.getNumber()));
    productResponse.setPageSize(Integer.valueOf(pageProducts.getSize()));
    productResponse.setTotalElements(Long.valueOf(pageProducts.getTotalElements()));
    productResponse.setTotalPages(Integer.valueOf(pageProducts.getTotalPages()));
    productResponse.setLastPage(pageProducts.isLast());
    return productResponse;
  }
  
  public ProductResponse searchProductByKeyword(String keyword, Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
    Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc") ? Sort.by(new String[] { sortBy }).ascending() : Sort.by(new String[] { sortBy }).descending();
    PageRequest pageRequest = PageRequest.of(pageNumber.intValue(), pageSize.intValue(), sortByAndOrder);
    Page<Product> pageProducts = this.productRepo.findByProductNameLike("%" + keyword + "%", (Pageable)pageRequest);
    List<Product> products = pageProducts.getContent();
    if (categoryId.longValue() != 0L && categoryId != null)
      products = (List<Product>)products.stream().filter(product -> {
            if (product.getCategory() != null && product.getCategory().getCategoryId() != null) {
              Long productCategoryId = product.getCategory().getCategoryId();
              return (productCategoryId == categoryId);
            } 
            return false;
          }).collect(Collectors.toList()); 
    List<ProductDTO> productDTOs = (List<ProductDTO>)products.stream().map(p -> (ProductDTO)this.modelMapper.map(p, ProductDTO.class)).collect(Collectors.toList());
    ProductResponse productResponse = new ProductResponse();
    productResponse.setContent(productDTOs);
    productResponse.setPageNumber(Integer.valueOf(pageProducts.getNumber()));
    productResponse.setPageSize(Integer.valueOf(pageProducts.getSize()));
    productResponse.setTotalElements(Long.valueOf(products.size()));
    productResponse.setTotalPages(Integer.valueOf((int)Math.ceil(products.size() / pageSize.intValue())));
    productResponse.setLastPage(pageProducts.isLast());
    return productResponse;
  }
  
  public ProductDTO updateProduct(Long productId, Product product) {
    Product productFromDB = (Product)this.productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
    if (productFromDB == null)
      throw new APIException("Product not found with productId: " + productId); 
    product.setImage(productFromDB.getImage());
    product.setProductId(productId);
    product.setCategory(productFromDB.getCategory());
    double specialPrice = product.getPrice() - product.getDiscount() * 0.01D * product.getPrice();
    product.setSpecialPrice(specialPrice);
    Product savedProduct = (Product)this.productRepo.save(product);
    List<Cart> carts = this.cartRepo.findCartsByProductId(productId);
    List<CartDTO> cartDTOs = (List<CartDTO>)carts.stream().map(cart -> {
          CartDTO cartDTO = (CartDTO)this.modelMapper.map(cart, CartDTO.class);
          List<ProductDTO> products = (List<ProductDTO>)cart.getCartItems().stream()
          .map(item -> (ProductDTO)this.modelMapper.map(item.getProduct(), ProductDTO.class))
          .collect(Collectors.toList());
          cartDTO.setProducts(products);
          return cartDTO;
        }).collect(Collectors.toList());
    cartDTOs.forEach(cart -> this.cartService.updateProductInCarts(cart.getCartId(), productId));
    return (ProductDTO)this.modelMapper.map(savedProduct, ProductDTO.class);
  }
  
  public ProductDTO updateProductImage(Long productId, MultipartFile image) throws IOException {
    Product productFromDB = (Product)this.productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
    if (productFromDB == null)
      throw new APIException("Product not found with productId: " + productId); 
    String fileName = this.fileService.uploadImage(this.path, image);
    productFromDB.setImage(fileName);
    Product updatedProduct = (Product)this.productRepo.save(productFromDB);
    return (ProductDTO)this.modelMapper.map(updatedProduct, ProductDTO.class);
  }
  
  public String deleteProduct(Long productId) {
    Product product = (Product)this.productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
    List<Cart> carts = this.cartRepo.findCartsByProductId(productId);
    carts.forEach(cart -> this.cartService.deleteProductFromCart(cart.getCartId(), productId));
    this.productRepo.delete(product);
    return "Product with productId: " + productId + " deleted successfully !!!";
  }
  
  public InputStream getProductImage(String fileName) throws FileNotFoundException {
    return this.fileService.getResource(this.path, fileName);
  }
}
