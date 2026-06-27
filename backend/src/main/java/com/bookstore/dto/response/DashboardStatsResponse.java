package com.bookstore.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class DashboardStatsResponse {

    private long activeUsers;
    private long activeBooks;
    private long inventoryUnits;
    private long recentOrders;
    private BigDecimal totalSales;
}
