package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Order;
import com.example.demo.enums.OrderStatus;
import com.example.demo.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	private final OrderService orderService;
	
	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}
	
	@PostMapping
	public Order createOrder(@RequestBody Order order) {
		return orderService.createOrder(order);
		
	}
	
	 @GetMapping("/{id}")
	    public Order getOrder(@PathVariable Long id) {
	        return orderService.getOrder(id);
	    }
	 
	 
	 @GetMapping
	 public List<Order> getOrders(@RequestParam(required = false) OrderStatus status){
		 return orderService.getOrders(status);
		 
	 }
	 
	 @DeleteMapping("/{id}")
	 public void cancelOrder(@PathVariable Long id) {
		 orderService.cancelOrder(id);
	 }
	

}
