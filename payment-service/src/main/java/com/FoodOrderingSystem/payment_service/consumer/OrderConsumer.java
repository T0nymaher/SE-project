package com.FoodOrderingSystem.payment_service.consumer;

import com.FoodOrderingSystem.payment_service.event.OrderPlacedEvent;
import com.FoodOrderingSystem.payment_service.event.PaymentCompletedEvent;
import com.FoodOrderingSystem.payment_service.producer.PaymentProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @Autowired
    private PaymentProducer paymentProducer;

    @KafkaListener(
            topics = "order-topic",
            groupId = "payment-group"
    )
    public void consume(OrderPlacedEvent event) {

        System.out.println("========== PAYMENT SERVICE RECEIVED ORDER ==========");
        System.out.println("Order ID: " + event.getOrderId());
        System.out.println("User ID: " + event.getUserId());
        System.out.println("Total Price: " + event.getTotalPrice());

        PaymentCompletedEvent paymentEvent =
                new PaymentCompletedEvent(
                        event.getOrderId(),
                        event.getUserId(),
                        event.getTotalPrice()
                );

        paymentProducer.sendPaymentCompletedEvent(paymentEvent);
    }
}