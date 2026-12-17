package com.bickynani.speaker.service;
import com.bickynani.speaker.entity.CustomerOrder;
import com.bickynani.speaker.repository.OrderRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class OrderService {
 private final OrderRepository repository;
 public OrderService(OrderRepository repository){this.repository=repository;}
 public CustomerOrder create(CustomerOrder order){
  if(order.getCustomerName()==null||order.getCustomerName().isBlank())throw new IllegalArgumentException("Customer name is required");
  if(order.getProductName()==null||order.getProductName().isBlank())throw new IllegalArgumentException("Product name is required");
  if(order.getOrderType()==null||!(order.getOrderType().equals("BUY")||order.getOrderType().equals("BOOK")))throw new IllegalArgumentException("Order type must be BUY or BOOK");
  if(order.getQuantity()==null||order.getQuantity()<1)order.setQuantity(1);
  return repository.save(order);
 }
 public List<CustomerOrder> all(){return repository.findAll();}
}