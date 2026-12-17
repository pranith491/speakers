package com.bickynani.speaker.controller;
import com.bickynani.speaker.entity.CustomerOrder;
import com.bickynani.speaker.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/orders")
public class OrderController {
 private final OrderService service;
 public OrderController(OrderService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public CustomerOrder create(@RequestBody CustomerOrder order){return service.create(order);}
 @GetMapping public List<CustomerOrder> all(){return service.all();}
}