package com.example.it210_session15_bai03.controller;

import com.example.it210_session15_bai03.model.Order;
import com.example.it210_session15_bai03.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping
    public String viewOrderHistory(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "ALL") String status,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            Model model) {

        Long currentUserId = 1L;

        Page<Order> orderPage = orderService.getOrderHistory(currentUserId, status, page, 10, sortBy, direction);

        model.addAttribute("orderPage", orderPage);
        model.addAttribute("currentStatus", status);
        model.addAttribute("currentSort", sortBy);
        model.addAttribute("currentDir", direction);

        return "order-history"; // Trả về file HTML/JSP
    }
}
