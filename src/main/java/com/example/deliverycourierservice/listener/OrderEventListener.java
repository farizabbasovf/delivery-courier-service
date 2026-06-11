package com.example.deliverycourierservice.listener;

import com.example.deliverycourierservice.config.RabbitMQConfig;
import com.example.deliverycourierservice.event.OrderAssignedEvent;
import com.example.deliverycourierservice.event.OrderDeliveredEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventListener {
    private final CourierService courierService;

    @RabbitListener(queues = RabbitMQConfig.ORDER_ASSIGNED_COURIER_QUEUE)
    public void handleOrderAssigned(OrderAssignedEvent event) {
        log.info("ORDER_ASSIGNED received: orderId={}, courierId={}",
                event.getOrderId(), event.getCourierId());
        courierService.markBusy(event.getCourierId());
    }

    @RabbitListener(queues = RabbitMQConfig.ORDER_DELIVERED_COURIER_QUEUE)
    public void handleOrderDelivered(OrderDeliveredEvent event) {
        log.info("ORDER_DELIVERED received: orderId={}, courierId={}",
                event.getOrderId(), event.getCourierId());
        courierService.markFree(event.getCourierId());
    }
}
