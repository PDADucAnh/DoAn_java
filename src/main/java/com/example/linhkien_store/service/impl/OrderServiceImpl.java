package com.example.linhkien_store.service.impl;

import com.example.linhkien_store.entity.Cart;
import com.example.linhkien_store.entity.CartItem;
import com.example.linhkien_store.entity.Order;
import com.example.linhkien_store.entity.OrderItem;
import com.example.linhkien_store.entity.Payment;
import com.example.linhkien_store.entity.Product;
import com.example.linhkien_store.exceptions.APIException;
import com.example.linhkien_store.exceptions.ResourceNotFoundException;
import com.example.linhkien_store.payloads.OrderDTO;
import com.example.linhkien_store.payloads.OrderItemDTO;
import com.example.linhkien_store.payloads.OrderResponse;
import com.example.linhkien_store.repository.CartItemRepo;
import com.example.linhkien_store.repository.CartRepo;
import com.example.linhkien_store.repository.OrderItemRepo;
import com.example.linhkien_store.repository.OrderRepo;
import com.example.linhkien_store.repository.PaymentRepo;
import com.example.linhkien_store.repository.UserRepo;
import com.example.linhkien_store.service.CartService;
import com.example.linhkien_store.service.OrderService;
import com.example.linhkien_store.service.UserService;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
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
public class OrderServiceImpl implements OrderService {
  @Autowired
  public UserRepo userRepo;
  
  @Autowired
  public CartRepo cartRepo;
  
  @Autowired
  public OrderRepo orderRepo;
  
  @Autowired
  private PaymentRepo paymentRepo;
  
  @Autowired
  public OrderItemRepo orderItemRepo;
  
  @Autowired
  public CartItemRepo cartItemRepo;
  
  @Autowired
  public UserService userService;
  
  @Autowired
  public CartService cartService;
  
  @Autowired
  public ModelMapper modelMapper;
  
  public OrderDTO placeOrder(String emailId, Long cartId, String paymentMethod) {
    Cart cart = this.cartRepo.findCartByEmailAndCartId(emailId, cartId);
    if (cart == null)
      throw new ResourceNotFoundException("Cart", "cartId", cartId); 
    Order order = new Order();
    order.setEmail(emailId);
    order.setOrderDate(LocalDate.now());
    order.setTotalAmount(cart.getTotalPrice());
    order.setOrderStatus("Order Accepted !");
    Payment payment = new Payment();
    payment.setOrder(order);
    payment.setPaymentMethod(paymentMethod);
    payment = (Payment)this.paymentRepo.save(payment);
    order.setPayment(payment);
    Order savedOrder = (Order)this.orderRepo.save(order);
    List<CartItem> cartItems = cart.getCartItems();
    if (cartItems.size() == 0)
      throw new APIException("Cart is empty"); 
    List<OrderItem> orderItems = new ArrayList<>();
    for (CartItem cartItem : cartItems) {
      OrderItem orderItem = new OrderItem();
      orderItem.setProduct(cartItem.getProduct());
      orderItem.setQuantity(cartItem.getQuantity());
      orderItem.setDiscount(cartItem.getDiscount());
      orderItem.setOrderedProductPrice(cartItem.getProductPrice());
      orderItem.setOrder(savedOrder);
      orderItems.add(orderItem);
    } 
    orderItems = this.orderItemRepo.saveAll(orderItems);
    cart.getCartItems().forEach(item -> {
          int quantity = item.getQuantity().intValue();
          Product product = item.getProduct();
          this.cartService.deleteProductFromCart(cartId, item.getProduct().getProductId());
          product.setQuantity(Integer.valueOf(product.getQuantity().intValue() - quantity));
        });
    OrderDTO orderDTO = (OrderDTO)this.modelMapper.map(savedOrder, OrderDTO.class);
    orderItems.forEach(item -> orderDTO.getOrderItems().add((OrderItemDTO)this.modelMapper.map(item, OrderItemDTO.class)));
    return orderDTO;
  }
  
  public List<OrderDTO> getOrdersByUser(String emailId) {
    List<Order> orders = this.orderRepo.findAllByEmail(emailId);
    List<OrderDTO> orderDTOs = (List<OrderDTO>)orders.stream().map(order -> (OrderDTO)this.modelMapper.map(order, OrderDTO.class)).collect(Collectors.toList());
    if (orderDTOs.size() == 0)
      throw new APIException("No orders placed yet by the user with email: " + emailId); 
    return orderDTOs;
  }
  
  public OrderDTO getOrder(String email, Long orderId) {
    Order order = this.orderRepo.findOrderByEmailAndOrderId(email, orderId);
    if (order == null)
      throw new ResourceNotFoundException("Order", "orderId", orderId); 
    return (OrderDTO)this.modelMapper.map(order, OrderDTO.class);
  }
  
  public OrderResponse getAllOrders(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
    Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc") ? Sort.by(new String[] { sortBy }).ascending() : Sort.by(new String[] { sortBy }).descending();
    PageRequest pageRequest = PageRequest.of(pageNumber.intValue(), pageSize.intValue(), sortByAndOrder);
    Page<Order> pageOrders = this.orderRepo.findAll((Pageable)pageRequest);
    List<Order> orders = pageOrders.getContent();
    List<OrderDTO> orderDTOs = (List<OrderDTO>)orders.stream().map(order -> (OrderDTO)this.modelMapper.map(order, OrderDTO.class)).collect(Collectors.toList());
    if (orderDTOs.size() == 0)
      throw new APIException("No orders placed yet by the users"); 
    OrderResponse orderResponse = new OrderResponse();
    orderResponse.setContent(orderDTOs);
    orderResponse.setPageNumber(Integer.valueOf(pageOrders.getNumber()));
    orderResponse.setPageSize(Integer.valueOf(pageOrders.getSize()));
    orderResponse.setTotalElements(Long.valueOf(pageOrders.getTotalElements()));
    orderResponse.setTotalPages(Integer.valueOf(pageOrders.getTotalPages()));
    orderResponse.setLastPage(pageOrders.isLast());
    return orderResponse;
  }
  
  public OrderDTO updateOrder(String emailId, Long orderId, String orderStatus) {
    Order order = this.orderRepo.findOrderByEmailAndOrderId(emailId, orderId);
    if (order == null)
      throw new ResourceNotFoundException("Order", "orderId", orderId); 
    order.setOrderStatus(orderStatus);
    return (OrderDTO)this.modelMapper.map(order, OrderDTO.class);
  }
}
