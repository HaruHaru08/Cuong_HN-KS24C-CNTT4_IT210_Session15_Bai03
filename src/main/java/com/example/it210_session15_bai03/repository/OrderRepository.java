package com.example.it210_session15_bai03.repository;

import com.example.it210_session15_bai03.model.Order;
import com.example.it210_session15_bai03.model.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Page<Order> findByUserIdAndStatus(Long userId, OrderStatus status, Pageable pageable);

    Page<Order> findByUserId(Long userId, Pageable pageable);
}
