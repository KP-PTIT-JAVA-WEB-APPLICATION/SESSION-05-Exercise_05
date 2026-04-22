package com.ptit.exercise_05.service;

import com.ptit.exercise_05.model.OrderItem;
import com.ptit.exercise_05.model.OrderSummary;
import com.ptit.exercise_05.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public OrderSummary processCurrentOrder() {
        List<OrderItem> items = repository.getMockCart();
        double subTotal = 0;

        for (OrderItem item : items) {
            subTotal += (item.getPrice() * item.getQuantity());
        }
        
        double tax = subTotal * 0.10;
        double total = subTotal + tax;

        OrderSummary summary = new OrderSummary();
        summary.setItems(items);
        summary.setSubTotal(subTotal);
        summary.setTax(tax);
        summary.setTotal(total);

        return summary;
    }
}