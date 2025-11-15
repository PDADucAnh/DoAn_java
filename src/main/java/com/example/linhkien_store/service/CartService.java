package com.example.linhkien_store.service;

import com.example.linhkien_store.payloads.CartDTO;
import java.util.List;

public interface CartService {
  CartDTO addProductToCart(Long paramLong1, Long paramLong2, Integer paramInteger);
  
  List<CartDTO> getAllCarts();
  
  CartDTO getCart(String paramString, Long paramLong);
  
  CartDTO updateProductQuantityInCart(Long paramLong1, Long paramLong2, Integer paramInteger);
  
  void updateProductInCarts(Long paramLong1, Long paramLong2);
  
  String deleteProductFromCart(Long paramLong1, Long paramLong2);
}
