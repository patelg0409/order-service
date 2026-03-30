package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Order;
import com.example.demo.enums.OrderStatus;
import com.example.demo.repository.OrderRepository;

import sun.jvm.hotspot.c1.Runtime1;

@Service
public class OrderService {

	private final OrderRepository orderRepository;

	public OrderService(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}

	public Order createOrder(Order order) {
		order.setOrderStatus(OrderStatus.PENDING);
		order.setCreateAt(LocalDateTime.now());
		order.getItems.forEach(item -> item.setOrder(order));
		
		return orderRepository.save(order);
		
		
	}
	
	public Order getOrder(Long id) {
		return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order Not Found"));
	}
	
	public List<Order> getOrders(OrderStatus status){
		if(status != null) {
			return orderRepository.findByStatus(status);
					
		}
		return orderRepository.findAll();
		
	}
	
	public void cancelOrder(Long id) {
		Order order = getOrder(id);
		if(order.getOrderStatus != OrderStatus.PENDING) {
			throw new RuntimeException("Order cannot be cancelled");
		}
		order.setStatus(OrderStatus.CANCELLED);
		orderRepository.save(order);
	}

}
