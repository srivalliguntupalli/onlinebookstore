package com.bookstore.dto.request;

import com.bookstore.model.OrderStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderStatusUpdateRequest {

    @NotNull
    private OrderStatus orderStatus;

    @Size(max = 80)
    private String trackingNumber;
}
