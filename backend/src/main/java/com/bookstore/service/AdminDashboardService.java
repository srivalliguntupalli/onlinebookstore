package com.bookstore.service;

import com.bookstore.dto.response.DashboardStatsResponse;

public interface AdminDashboardService {

    DashboardStatsResponse getStats();
}
