package com.FoodOrderingSystem.delivery_service.consumer;

import com.FoodOrderingSystem.delivery_service.event.PaymentCompletedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentConsumer {

    @KafkaListener(
            topics = "payment-topic",
            groupId = "delivery-group"
    )
    public void consume(PaymentCompletedEvent event) {

        System.out.println("========== DELIVERY SERVICE RECEIVED PAYMENT ==========");
        System.out.println("Order ID: " + event.getOrderId());
        System.out.println("User ID: " + event.getUserId());
        System.out.println("Total Price: " + event.getTotalPrice());
    }
}