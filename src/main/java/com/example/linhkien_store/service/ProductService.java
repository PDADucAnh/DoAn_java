package com.example.linhkien_store.service;

import com.example.linhkien_store.entity.Product;
import com.example.linhkien_store.payloads.ProductDTO;
import com.example.linhkien_store.payloads.ProductResponse;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import org.springframework.web.multipart.MultipartFile;

public interface ProductService {
  ProductDTO addProduct(Long paramLong, Product paramProduct);
  
  ProductResponse getAllProducts(Integer paramInteger1, Integer paramInteger2, String paramString1, String paramString2);
  
  ProductResponse searchByCategory(Long paramLong, Integer paramInteger1, Integer paramInteger2, String paramString1, String paramString2);
  
  ProductDTO updateProduct(Long paramLong, Product paramProduct);
  
  ProductDTO updateProductImage(Long paramLong, MultipartFile paramMultipartFile) throws IOException;
  
  InputStream getProductImage(String paramString) throws FileNotFoundException;
  
  ProductResponse searchProductByKeyword(String paramString1, Long paramLong, Integer paramInteger1, Integer paramInteger2, String paramString2, String paramString3);
  
  String deleteProduct(Long paramLong);
  
  ProductDTO getProductById(Long paramLong);
}
