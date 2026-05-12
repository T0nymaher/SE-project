package com.FoodOrderingSystem.payment_service.consumer;

import com.FoodOrderingSystem.payment_service.event.OrderPlacedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @KafkaListener(
            topics = "order-topic",
            groupId = "payment-group"
    )
    public void consume(OrderPlacedEvent event) {

        System.out.println("========== PAYMENT SERVICE RECEIVED ORDER ==========");
        System.out.println("Order ID: " + event.getOrderId());
        System.out.println("User ID: " + event.getUserId());
        System.out.println("Total Price: " + event.getTotalPrice());
    }
}