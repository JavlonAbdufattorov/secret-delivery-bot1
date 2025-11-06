package com.example.secretdeliverybot.model;

import java.time.LocalDateTime;

import com.example.secretdeliverybot.model.enums.OrderStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String uniqueCode;

    private String recipientName;
    private String recipientAddress;
    private String message;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @ManyToOne
    @JoinColumn(name = "courier_id")
    private Courier courier;

    private Long senderTelegramId;
    private LocalDateTime createdAt;

    // Конструкторы
    public Order() {
    }

    public Order(Long id, String uniqueCode, String recipientName, String recipientAddress, 
                 String message, OrderStatus status, Courier courier, Long senderTelegramId, 
                 LocalDateTime createdAt) {
        this.id = id;
        this.uniqueCode = uniqueCode;
        this.recipientName = recipientName;
        this.recipientAddress = recipientAddress;
        this.message = message;
        this.status = status;
        this.courier = courier;
        this.senderTelegramId = senderTelegramId;
        this.createdAt = createdAt;
    }

    // Геттеры
    public Long getId() {
        return id;
    }

    public String getUniqueCode() {
        return uniqueCode;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public String getRecipientAddress() {
        return recipientAddress;
    }

    public String getMessage() {
        return message;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Courier getCourier() {
        return courier;
    }

    public Long getSenderTelegramId() {
        return senderTelegramId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Сеттеры
    public void setId(Long id) {
        this.id = id;
    }

    public void setUniqueCode(String uniqueCode) {
        this.uniqueCode = uniqueCode;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public void setRecipientAddress(String recipientAddress) {
        this.recipientAddress = recipientAddress;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void setCourier(Courier courier) {
        this.courier = courier;
    }

    public void setSenderTelegramId(Long senderTelegramId) {
        this.senderTelegramId = senderTelegramId;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        if (status == null) {
            status = OrderStatus.NEW;
        }
    }

    // Builder pattern
    public static OrderBuilder builder() {
        return new OrderBuilder();
    }

    public static class OrderBuilder {
        private Long id;
        private String uniqueCode;
        private String recipientName;
        private String recipientAddress;
        private String message;
        private OrderStatus status;
        private Courier courier;
        private Long senderTelegramId;
        private LocalDateTime createdAt;

        public OrderBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public OrderBuilder uniqueCode(String uniqueCode) {
            this.uniqueCode = uniqueCode;
            return this;
        }

        public OrderBuilder recipientName(String recipientName) {
            this.recipientName = recipientName;
            return this;
        }

        public OrderBuilder recipientAddress(String recipientAddress) {
            this.recipientAddress = recipientAddress;
            return this;
        }

        public OrderBuilder message(String message) {
            this.message = message;
            return this;
        }

        public OrderBuilder status(OrderStatus status) {
            this.status = status;
            return this;
        }

        public OrderBuilder courier(Courier courier) {
            this.courier = courier;
            return this;
        }

        public OrderBuilder senderTelegramId(Long senderTelegramId) {
            this.senderTelegramId = senderTelegramId;
            return this;
        }

        public OrderBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Order build() {
            return new Order(id, uniqueCode, recipientName, recipientAddress, message, 
                           status, courier, senderTelegramId, createdAt);
        }
    }
}