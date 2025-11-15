package com.example.linhkien_store.service;

import com.example.linhkien_store.entity.Category;
import com.example.linhkien_store.payloads.CategoryDTO;
import com.example.linhkien_store.payloads.CategoryResponse;

public interface CategoryService {
  CategoryDTO createCategory(Category paramCategory);
  
  CategoryResponse getCategories(Integer paramInteger1, Integer paramInteger2, String paramString1, String paramString2);
  
  CategoryDTO getCategoryById(Long paramLong);
  
  CategoryDTO updateCategory(Category paramCategory, Long paramLong);
  
  String deleteCategory(Long paramLong);
}
