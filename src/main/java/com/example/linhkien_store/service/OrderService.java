package com.example.linhkien_store.service;

import com.example.linhkien_store.payloads.OrderDTO;
import com.example.linhkien_store.payloads.OrderResponse;
import java.util.List;

public interface OrderService {
  OrderDTO placeOrder(String paramString1, Long paramLong, String paramString2);
  
  OrderDTO getOrder(String paramString, Long paramLong);
  
  List<OrderDTO> getOrdersByUser(String paramString);
  
  OrderResponse getAllOrders(Integer paramInteger1, Integer paramInteger2, String paramString1, String paramString2);
  
  OrderDTO updateOrder(String paramString1, Long paramLong, String paramString2);
}
