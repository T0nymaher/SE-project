package com.FoodOrderingSystem.payment_service.event;

public class OrderPlacedEvent {

    private Long orderId;
    private Long userId;
    private Double totalPrice;

    public OrderPlacedEvent() {
    }

    public OrderPlacedEvent(Long orderId, Long userId, Double totalPrice) {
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