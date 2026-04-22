package com.ptit.exercise_05.controller;

import com.ptit.exercise_05.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OrderController {
    
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/quick-order";
    }

    @GetMapping("/quick-order")
    public String showQuickOrder(Model model) {
        model.addAttribute("summary", orderService.processCurrentOrder());
        return "order/quick-order";
    }
}