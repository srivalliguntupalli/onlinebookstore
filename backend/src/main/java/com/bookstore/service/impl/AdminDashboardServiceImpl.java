package com.bookstore.service.impl;

import com.bookstore.dto.response.DashboardStatsResponse;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.OrderRepository;
import com.bookstore.repository.UserRepository;
import com.bookstore.service.AdminDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final OrderRepository orderRepository;

    @Override
    @Transactional(readOnly = true)
    public DashboardStatsResponse getStats() {
        return DashboardStatsResponse.builder()
                .activeUsers(userRepository.countActiveUsers())
                .activeBooks(bookRepository.countActiveBooks())
                .inventoryUnits(bookRepository.countInventoryUnits())
                .recentOrders(orderRepository.countOrdersFrom(LocalDateTime.now().minusDays(30)))
                .totalSales(orderRepository.calculateTotalSales())
                .build();
    }
}
