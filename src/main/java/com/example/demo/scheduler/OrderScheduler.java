package com.example.demo.scheduler;

import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;

import com.example.demo.entity.Order;
import com.example.demo.enums.OrderStatus;
import com.example.demo.repository.OrderRepository;

public class OrderScheduler {
	
	private OrderRepository orderRepository;
	
	public OrderScheduler(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}
	
	@Scheduled(fixedRate = 300000)
	public void updatePendingOrders() {
		List<Order> orders = orderRepository.findByStatus(OrderStatus.PENDING);
		
		orders.stream().forEach(order -> order.setStatus(OrderStatus.PROCESSING));
		orderRepository.saveAll(orders);
	}

}
