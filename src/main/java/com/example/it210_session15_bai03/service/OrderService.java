package com.example.it210_session15_bai03.service;

import com.example.it210_session15_bai03.model.Order;
import com.example.it210_session15_bai03.model.OrderStatus;
import com.example.it210_session15_bai03.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public Page<Order> getOrderHistory(Long userId, String statusStr, int page, int size, String sortBy, String direction) {

        // --- XỬ LÝ BẪY 2: Lỗi tham số sắp xếp ---
        // Danh sách các cột hợp lệ trong Database/Entity
        List<String> validFields = Arrays.asList("createdAt", "totalAmount", "status");
        if (!validFields.contains(sortBy)) {
            sortBy = "createdAt"; // Mặc định nếu người dùng nhập "cot_linh_tinh"
        }

        Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

        // --- XỬ LÝ BẪY 1: Tràn viền phân trang (Phần 1: Số âm) ---
        if (page < 0) page = 0;

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Order> result;

        if (statusStr == null || statusStr.equals("ALL")) {
            result = orderRepository.findByUserId(userId, pageable);
        } else {
            OrderStatus status = OrderStatus.valueOf(statusStr);
            result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
        }

        if (page >= result.getTotalPages() && result.getTotalPages() > 0) {
            pageable = PageRequest.of(result.getTotalPages() - 1, size, sort);
            return (statusStr == null || statusStr.equals("ALL"))
                    ? orderRepository.findByUserId(userId, pageable)
                    : orderRepository.findByUserIdAndStatus(userId, OrderStatus.valueOf(statusStr), pageable);
        }

        return result;
    }
}
