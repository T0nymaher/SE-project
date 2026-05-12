package com.FoodOrderingSystem.delivery_service.event;

public class PaymentCompletedEvent {

    private Long orderId;
    private Long userId;
    private Double totalPrice;

    public PaymentCompletedEvent() {
    }

    public PaymentCompletedEvent(Long orderId, Long userId, Double totalPrice) {
        this.orderId = orderId;
        this.userId = userId;
        this.totalPrice = totalPrice;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }
}