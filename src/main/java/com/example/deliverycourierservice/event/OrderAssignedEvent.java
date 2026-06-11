package com.example.deliverycourierservice.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderAssignedEvent {
    private String orderId;
    private String courierId;
    private String customerId;
}
