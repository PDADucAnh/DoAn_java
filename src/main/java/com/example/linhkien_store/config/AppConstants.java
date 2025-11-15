package com.example.linhkien_store.config;

public class AppConstants {
  public static final String PAGE_NUMBER = "0";
  
  public static final String PAGE_SIZE = "5";
  
  public static final String SORT_CATEGORIES_BY = "categoryId";
  
  public static final String SORT_PRODUCTS_BY = "productId";
  
  public static final String SORT_USERS_BY = "userId";
  
  public static final String SORT_ORDERS_BY = "totalAmount";
  
  public static final String SORT_DIR = "asc";
  
  public static final Long ADMIN_ID = Long.valueOf(101L);
  
  public static final Long USER_ID = Long.valueOf(102L);
  
  public static final long JWT_TOKEN_VALIDITY = 18000L;
  
  public static final String[] PUBLIC_URLS = new String[] { "/v3/api-docs/**", "/swagger-ui/**", "/api/register/**", "/api/login", "/api/public/products/image/**" };
  
  public static final String[] USER_URLS = new String[] { "/api/public/**" };
  
  public static final String[] ADMIN_URLS = new String[] { "/api/admin/**" };
}
