package com.example.linhkien_store.service.impl;

import com.example.linhkien_store.config.AppConstants;
import com.example.linhkien_store.entity.Address;
import com.example.linhkien_store.entity.Cart;
import com.example.linhkien_store.entity.CartItem;
import com.example.linhkien_store.entity.Role;
import com.example.linhkien_store.entity.User;
import com.example.linhkien_store.exceptions.APIException;
import com.example.linhkien_store.exceptions.ResourceNotFoundException;
import com.example.linhkien_store.payloads.AddressDTO;
import com.example.linhkien_store.payloads.CartDTO;
import com.example.linhkien_store.payloads.ProductDTO;
import com.example.linhkien_store.payloads.UserDTO;
import com.example.linhkien_store.payloads.UserResponse;
import com.example.linhkien_store.repository.AddressRepo;
import com.example.linhkien_store.repository.RoleRepo;
import com.example.linhkien_store.repository.UserRepo;
import com.example.linhkien_store.service.CartService;
import com.example.linhkien_store.service.UserService;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Transactional
@Service
public class UserServiceImpl implements UserService {
  @Autowired
  private UserRepo userRepo;

  @Autowired
  private RoleRepo roleRepo;

  @Autowired
  private AddressRepo addressRepo;

  @Autowired
  private CartService cartService;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Autowired
  private ModelMapper modelMapper;

  @Override
  public UserDTO registerUser(UserDTO userDTO) {
    try {
      User user = (User) this.modelMapper.map(userDTO, User.class);
      Cart cart = new Cart();
      cart.setUser(user);
      user.setCart(cart);
      Role role = this.roleRepo.findById(AppConstants.USER_ID).get();
      user.getRoles().add(role);
      String country = userDTO.getAddress().getCountry();
      String state = userDTO.getAddress().getState();
      String city = userDTO.getAddress().getCity();
      String pincode = userDTO.getAddress().getPincode();
      String street = userDTO.getAddress().getStreet();
      String buildingName = userDTO.getAddress().getBuildingName();
      Address address = this.addressRepo.findByCountryAndStateAndCityAndPincodeAndStreetAndBuildingName(country, state,
          city, pincode, street, buildingName);
      if (address == null) {
        address = new Address(country, state, city, pincode, street, buildingName);
        address = (Address) this.addressRepo.save(address);
      }
      user.setAddresses(List.of(address));
      User registeredUser = (User) this.userRepo.save(user);
      cart.setUser(registeredUser);
      userDTO = (UserDTO) this.modelMapper.map(registeredUser, UserDTO.class);
      userDTO.setAddress(
          (AddressDTO) this.modelMapper.map(user.getAddresses().stream().findFirst().get(), AddressDTO.class));
      return userDTO;
    } catch (DataIntegrityViolationException e) {
      throw new APIException("User already exists with emailId: " + userDTO.getEmail());
    }
  }

  @Override
  public UserResponse getAllUsers(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
    Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc") ? Sort.by(new String[] { sortBy }).ascending()
        : Sort.by(new String[] { sortBy }).descending();
    PageRequest pageRequest = PageRequest.of(pageNumber.intValue(), pageSize.intValue(), sortByAndOrder);
    Page<User> pageUsers = this.userRepo.findAll((Pageable) pageRequest);
    List<User> users = pageUsers.getContent();
    if (users.size() == 0)
      throw new APIException("No User exists !!!");
    List<UserDTO> userDTOs = (List<UserDTO>) users.stream().map(user -> {
      UserDTO dto = (UserDTO) this.modelMapper.map(user, UserDTO.class);
      if (user.getAddresses().size() != 0)
        dto.setAddress(
            (AddressDTO) this.modelMapper.map(user.getAddresses().stream().findFirst().get(), AddressDTO.class));
      CartDTO cart = (CartDTO) this.modelMapper.map(user.getCart(), CartDTO.class);
      List<ProductDTO> products = (List<ProductDTO>) user.getCart().getCartItems().stream()
          .map(item -> (ProductDTO) this.modelMapper.map(item.getProduct(), ProductDTO.class))
          .collect(Collectors.toList());
      dto.setCart(cart);
      dto.getCart().setProducts(products);
      return dto;
    }).collect(Collectors.toList());
    UserResponse userResponse = new UserResponse();
    userResponse.setContent(userDTOs);
    userResponse.setPageNumber(Integer.valueOf(pageUsers.getNumber()));
    userResponse.setPageSize(Integer.valueOf(pageUsers.getSize()));
    userResponse.setTotalElements(Long.valueOf(pageUsers.getTotalElements()));
    userResponse.setTotalPages(Integer.valueOf(pageUsers.getTotalPages()));
    userResponse.setLastPage(pageUsers.isLast());
    return userResponse;
  }

  public UserDTO getUserById(Long userId) {
    User user = (User) this.userRepo.findById(userId)
        .orElseThrow(() -> new ResourceNotFoundException("User", "userId", userId));
    UserDTO userDTO = (UserDTO) this.modelMapper.map(user, UserDTO.class);
    userDTO.setAddress(
        (AddressDTO) this.modelMapper.map(user.getAddresses().stream().findFirst().get(), AddressDTO.class));
    CartDTO cart = (CartDTO) this.modelMapper.map(user.getCart(), CartDTO.class);
    List<ProductDTO> products = (List<ProductDTO>) user.getCart().getCartItems().stream()
        .map(item -> (ProductDTO) this.modelMapper.map(item.getProduct(), ProductDTO.class))
        .collect(Collectors.toList());
    userDTO.setCart(cart);
    userDTO.getCart().setProducts(products);
    return userDTO;
  }

  @Override
  public UserDTO getUserByEmail(String email) {
    User user = (User) this.userRepo.findByEmail(email)
        .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    UserDTO userDTO = (UserDTO) this.modelMapper.map(user, UserDTO.class);
    if (user.getAddresses() != null && !user.getAddresses().isEmpty())
      userDTO.setAddress(
          (AddressDTO) this.modelMapper.map(user.getAddresses().stream().findFirst().get(), AddressDTO.class));
    if (user.getCart() != null) {
      CartDTO cart = (CartDTO) this.modelMapper.map(user.getCart(), CartDTO.class);
      List<ProductDTO> products = (List<ProductDTO>) user.getCart().getCartItems().stream()
          .map(item -> (ProductDTO) this.modelMapper.map(item.getProduct(), ProductDTO.class))
          .collect(Collectors.toList());
      cart.setProducts(products);
      userDTO.setCart(cart);
    }
    return userDTO;
  }

  public UserDTO updateUser(Long userId, UserDTO userDTO) {
    User user = (User) this.userRepo.findById(userId)
        .orElseThrow(() -> new ResourceNotFoundException("User", "userId", userId));
    String encodedPass = this.passwordEncoder.encode(userDTO.getPassword());
    user.setFirstName(userDTO.getFirstName());
    user.setLastName(userDTO.getLastName());
    user.setMobileNumber(userDTO.getMobileNumber());
    user.setEmail(userDTO.getEmail());
    user.setPassword(encodedPass);
    if (userDTO.getAddress() != null) {
      String country = userDTO.getAddress().getCountry();
      String state = userDTO.getAddress().getState();
      String city = userDTO.getAddress().getCity();
      String pincode = userDTO.getAddress().getPincode();
      String street = userDTO.getAddress().getStreet();
      String buildingName = userDTO.getAddress().getBuildingName();
      Address address = this.addressRepo.findByCountryAndStateAndCityAndPincodeAndStreetAndBuildingName(country, state,
          city, pincode, street, buildingName);
      if (address == null) {
        address = new Address(country, state, city, pincode, street, buildingName);
        address = (Address) this.addressRepo.save(address);
        user.setAddresses(List.of(address));
      }
    }
    userDTO = (UserDTO) this.modelMapper.map(user, UserDTO.class);
    userDTO.setAddress(
        (AddressDTO) this.modelMapper.map(user.getAddresses().stream().findFirst().get(), AddressDTO.class));
    CartDTO cart = (CartDTO) this.modelMapper.map(user.getCart(), CartDTO.class);
    List<ProductDTO> products = (List<ProductDTO>) user.getCart().getCartItems().stream()
        .map(item -> (ProductDTO) this.modelMapper.map(item.getProduct(), ProductDTO.class))
        .collect(Collectors.toList());
    userDTO.setCart(cart);
    userDTO.getCart().setProducts(products);
    return userDTO;
  }

  public UserDTO updateUserRoles(Long userId, Long roleIds) {
    try {
      User user = (User) this.userRepo.findById(userId)
          .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
      user.getRoles().clear();
      if (roleIds == AppConstants.ADMIN_ID) {
        Role role1 = this.roleRepo.findById(AppConstants.ADMIN_ID).get();
        user.getRoles().add(role1);
      }
      Role role = this.roleRepo.findById(AppConstants.USER_ID).get();
      user.getRoles().add(role);
      User updatedUser = (User) this.userRepo.save(user);
      UserDTO userDTO = (UserDTO) this.modelMapper.map(updatedUser, UserDTO.class);
      return userDTO;
    } catch (Exception e) {
      throw new APIException("Error updating user roles: " + e.getMessage());
    }
  }

  public String deleteUser(Long userId) {
    User user = (User) this.userRepo.findById(userId)
        .orElseThrow(() -> new ResourceNotFoundException("User", "userId", userId));
    List<CartItem> cartItems = user.getCart().getCartItems();
    Long cartId = user.getCart().getCartId();
    cartItems.forEach(item -> {
      Long productId = item.getProduct().getProductId();
      this.cartService.deleteProductFromCart(cartId, productId);
    });
    this.userRepo.delete(user);
    return "User with userId " + userId + " deleted successfully!!!";
  }
}
