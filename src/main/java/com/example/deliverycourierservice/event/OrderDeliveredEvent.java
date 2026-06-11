package com.example.deliverycourierservice.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDeliveredEvent {
    private String orderId;
    private String courierId;
    private String customerId;
    private BigDecimal orderPrice;
    private LocalDateTime deliveredAt;
}
