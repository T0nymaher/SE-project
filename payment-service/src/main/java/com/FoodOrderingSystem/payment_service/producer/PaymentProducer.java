package com.FoodOrderingSystem.payment_service.producer;

import com.FoodOrderingSystem.payment_service.event.PaymentCompletedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentProducer {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendPaymentCompletedEvent(PaymentCompletedEvent event) {

        System.out.println("========== SENDING PAYMENT COMPLETED EVENT ==========");
        System.out.println("Order ID: " + event.getOrderId());

        kafkaTemplate.send("payment-topic", event);
    }
}