package com.example.linhkien_store.service.impl;

import com.example.linhkien_store.entity.Category;
import com.example.linhkien_store.entity.Product;
import com.example.linhkien_store.exceptions.ResourceNotFoundException;
import com.example.linhkien_store.payloads.CategoryDTO;
import com.example.linhkien_store.payloads.CategoryResponse;
import com.example.linhkien_store.repository.CategoryRepo;
import com.example.linhkien_store.service.CategoryService;
import com.example.linhkien_store.service.ProductService;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Transactional
@Service
public class CategoryServiceImpl implements CategoryService {
  @Autowired
  private CategoryRepo categoryRepo;
  
  @Autowired
  private ProductService productService;
  
  @Autowired
  private ModelMapper modelMapper;
  
  public CategoryDTO createCategory(Category category) {
    Category savedCategory = this.categoryRepo.findByCategoryName(category.getCategoryName());
    savedCategory = (Category)this.categoryRepo.save(category);
    return (CategoryDTO)this.modelMapper.map(savedCategory, CategoryDTO.class);
  }
  
  public CategoryResponse getCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
    Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc") ? Sort.by(new String[] { sortBy }).ascending() : Sort.by(new String[] { sortBy }).descending();
    PageRequest pageRequest = PageRequest.of(pageNumber.intValue(), pageSize.intValue(), sortByAndOrder);
    Page<Category> pageCategories = this.categoryRepo.findAll((Pageable)pageRequest);
    List<Category> categories = pageCategories.getContent();
    List<CategoryDTO> categoryDTOs = (List<CategoryDTO>)categories.stream().map(category -> (CategoryDTO)this.modelMapper.map(category, CategoryDTO.class)).collect(Collectors.toList());
    CategoryResponse categoryResponse = new CategoryResponse();
    categoryResponse.setContent(categoryDTOs);
    categoryResponse.setPageNumber(Integer.valueOf(pageCategories.getNumber()));
    categoryResponse.setPageSize(Integer.valueOf(pageCategories.getSize()));
    categoryResponse.setTotalElements(Long.valueOf(pageCategories.getTotalElements()));
    categoryResponse.setTotalPages(Integer.valueOf(pageCategories.getTotalPages()));
    categoryResponse.setLastPage(pageCategories.isLast());
    return categoryResponse;
  }
  
  public CategoryDTO getCategoryById(Long categoryId) {
    Optional<Category> categoryOptional = this.categoryRepo.findById(categoryId);
    if (categoryOptional.isPresent()) {
      Category category = categoryOptional.get();
      return (CategoryDTO)this.modelMapper.map(category, CategoryDTO.class);
    } 
    throw new ResourceNotFoundException("Category", "categoryId", categoryId);
  }
  
  public CategoryDTO updateCategory(Category category, Long categoryId) {
    Category savedCategory = (Category)this.categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));
    category.setCategoryId(categoryId);
    savedCategory = (Category)this.categoryRepo.save(category);
    return (CategoryDTO)this.modelMapper.map(savedCategory, CategoryDTO.class);
  }
  
  public String deleteCategory(Long categoryId) {
    Category category = (Category)this.categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));
    List<Product> products = category.getProducts();
    products.forEach(product -> this.productService.deleteProduct(product.getProductId()));
    this.categoryRepo.delete(category);
    return "Category with categoryId: " + categoryId + " deleted successfully !!!";
  }
}
