package com.ptit.exercise_05.repository;

import com.ptit.exercise_05.model.OrderItem;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class OrderRepository {
    public List<OrderItem> getMockCart() {
        return Arrays.asList(
            new OrderItem("Phở Bò", 2, 50000),
            new OrderItem("Trà Đá", 2, 5000),
            new OrderItem("Quẩy", 1, 10000)
        );
    }
}