package com.example.linhkien_store.service.impl;

import com.example.linhkien_store.entity.Cart;
import com.example.linhkien_store.entity.CartItem;
import com.example.linhkien_store.entity.Product;
import com.example.linhkien_store.exceptions.APIException;
import com.example.linhkien_store.exceptions.ResourceNotFoundException;
import com.example.linhkien_store.payloads.CartDTO;
import com.example.linhkien_store.payloads.ProductDTO;
import com.example.linhkien_store.repository.CartItemRepo;
import com.example.linhkien_store.repository.CartRepo;
import com.example.linhkien_store.repository.ProductRepo;
import com.example.linhkien_store.service.CartService;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Transactional
@Service
public class CartServiceImpl implements CartService {
  @Autowired
  private CartRepo cartRepo;
  
  @Autowired
  private ProductRepo productRepo;
  
  @Autowired
  private CartItemRepo cartItemRepo;
  
  @Autowired
  private ModelMapper modelMapper;
  
  public CartDTO addProductToCart(Long cartId, Long productId, Integer quantity) {
    Cart cart = (Cart)this.cartRepo.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart", "cartId", cartId));
    Product product = (Product)this.productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
    CartItem cartItem = this.cartItemRepo.findCartItemByProductIdAndCartId(cartId, productId);
    if (cartItem != null)
      throw new APIException("Product " + product.getProductName() + " already exists in the cart"); 
    if (product.getQuantity().intValue() == 0)
      throw new APIException(product.getProductName() + " is not available"); 
    if (product.getQuantity().intValue() < quantity.intValue())
      throw new APIException("Please, make an order of the " + product.getProductName() + " less than or equal to the quantity " + product
          .getQuantity() + "."); 
    CartItem newCartItem = new CartItem();
    newCartItem.setProduct(product);
    newCartItem.setCart(cart);
    newCartItem.setQuantity(quantity);
    newCartItem.setDiscount(product.getDiscount());
    newCartItem.setProductPrice(product.getSpecialPrice());
    this.cartItemRepo.save(newCartItem);
    product.setQuantity(Integer.valueOf(product.getQuantity().intValue() - quantity.intValue()));
    cart.setTotalPrice(Double.valueOf(cart.getTotalPrice().doubleValue() + product.getSpecialPrice() * quantity.intValue()));
    CartDTO cartDTO = (CartDTO)this.modelMapper.map(cart, CartDTO.class);
    List<ProductDTO> productDTOs = (List<ProductDTO>)cart.getCartItems().stream().map(p -> (ProductDTO)this.modelMapper.map(p.getProduct(), ProductDTO.class)).collect(Collectors.toList());
    cartDTO.setProducts(productDTOs);
    return cartDTO;
  }
  
  public List<CartDTO> getAllCarts() {
    List<Cart> carts = this.cartRepo.findAll();
    if (carts.size() == 0)
      throw new APIException("No cart exists"); 
    List<CartDTO> cartDTOs = (List<CartDTO>)carts.stream().map(cart -> {
          CartDTO cartDTO = (CartDTO)this.modelMapper.map(cart, CartDTO.class);
          List<ProductDTO> products = (List<ProductDTO>)cart.getCartItems().stream()
          .map(item -> (ProductDTO)this.modelMapper.map(item.getProduct(), ProductDTO.class))
          .collect(Collectors.toList());
          cartDTO.setProducts(products);
          return cartDTO;
        }).collect(Collectors.toList());
    return cartDTOs;
  }
  
  public CartDTO getCart(String emailId, Long cartId) {
    Cart cart = this.cartRepo.findCartByEmailAndCartId(emailId, cartId);
    if (cart == null)
      throw new ResourceNotFoundException("Cart", "cartId", cartId); 
    CartDTO cartDTO = (CartDTO)this.modelMapper.map(cart, CartDTO.class);
    List<ProductDTO> products = (List<ProductDTO>)cart.getCartItems().stream().map(p -> (ProductDTO)this.modelMapper.map(p.getProduct(), ProductDTO.class)).collect(Collectors.toList());
    cartDTO.setProducts(products);
    return cartDTO;
  }
  
  public void updateProductInCarts(Long cartId, Long productId) {
    Cart cart = (Cart)this.cartRepo.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart", "cartId", cartId));
    Product product = (Product)this.productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
    CartItem cartItem = this.cartItemRepo.findCartItemByProductIdAndCartId(cartId, productId);
    if (cartItem == null)
      throw new APIException("Product " + product.getProductName() + " not available in the cart!!!"); 
    double cartPrice = cart.getTotalPrice().doubleValue() - cartItem.getProductPrice() * cartItem.getQuantity().intValue();
    cartItem.setProductPrice(product.getSpecialPrice());
    cart.setTotalPrice(Double.valueOf(cartPrice + cartItem.getProductPrice() * cartItem.getQuantity().intValue()));
    cartItem = (CartItem)this.cartItemRepo.save(cartItem);
  }
  
  @Override
  public CartDTO updateProductQuantityInCart(Long cartId, Long productId, Integer quantity) {
    Cart cart = (Cart)this.cartRepo.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart", "cartId", cartId));
    Product product = (Product)this.productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));
    if (product.getQuantity().intValue() == 0)
      throw new APIException(product.getProductName() + " is not available"); 
    if (product.getQuantity().intValue() < quantity.intValue())
      throw new APIException("Please, make an order of the " + product.getProductName() + " less than or equal to the quantity " + product
          .getQuantity() + "."); 
    CartItem cartItem = this.cartItemRepo.findCartItemByProductIdAndCartId(cartId, productId);
    if (cartItem == null)
      throw new APIException("Product " + product.getProductName() + " not available in the cart!!!"); 
    double cartPrice = cart.getTotalPrice().doubleValue() - cartItem.getProductPrice() * cartItem.getQuantity().intValue();
    product.setQuantity(Integer.valueOf(product.getQuantity().intValue() + cartItem.getQuantity().intValue() - quantity.intValue()));
    cartItem.setProductPrice(product.getSpecialPrice());
    cartItem.setQuantity(quantity);
    cartItem.setDiscount(product.getDiscount());
    cart.setTotalPrice(Double.valueOf(cartPrice + cartItem.getProductPrice() * quantity.intValue()));
    cartItem = (CartItem)this.cartItemRepo.save(cartItem);
    CartDTO cartDTO = (CartDTO)this.modelMapper.map(cart, CartDTO.class);
    List<ProductDTO> productDTOs = (List<ProductDTO>)cart.getCartItems().stream().map(p -> (ProductDTO)this.modelMapper.map(p.getProduct(), ProductDTO.class)).collect(Collectors.toList());
    cartDTO.setProducts(productDTOs);
    return cartDTO;
  }
  
  @Override
  public String deleteProductFromCart(Long cartId, Long productId) {
    Cart cart = (Cart)this.cartRepo.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart", "cartId", cartId));
    CartItem cartItem = this.cartItemRepo.findCartItemByProductIdAndCartId(cartId, productId);
    if (cartItem == null)
      throw new ResourceNotFoundException("Product", "productId", productId); 
    cart.setTotalPrice(Double.valueOf(cart.getTotalPrice().doubleValue() - cartItem.getProductPrice() * cartItem.getQuantity().intValue()));
    Product product = cartItem.getProduct();
    product.setQuantity(Integer.valueOf(product.getQuantity().intValue() + cartItem.getQuantity().intValue()));
    this.cartItemRepo.deleteCartItemByProductIdAndCartId(cartId, productId);
    return "Product " + cartItem.getProduct().getProductName() + " removed from the cart !!!";
  }
}
