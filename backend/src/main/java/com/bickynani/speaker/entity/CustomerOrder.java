package com.bickynani.speaker.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="speaker_orders")
public class CustomerOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String customerName;
 private String customerEmail;
 private Long productId;
 private String productName;
 private String orderType;
 private Integer quantity;
 private LocalDateTime createdAt;
 @PrePersist void onCreate(){createdAt=LocalDateTime.now();}
 public Long getId(){return id;} public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;}
 public String getCustomerEmail(){return customerEmail;} public void setCustomerEmail(String v){customerEmail=v;}
 public Long getProductId(){return productId;} public void setProductId(Long v){productId=v;}
 public String getProductName(){return productName;} public void setProductName(String v){productName=v;}
 public String getOrderType(){return orderType;} public void setOrderType(String v){orderType=v;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}