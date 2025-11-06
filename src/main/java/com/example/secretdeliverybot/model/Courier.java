package com.example.secretdeliverybot.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "couriers")
public class Courier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true) // Добавьте это, если telegramId должен быть уникальным
    private Long telegramId; // ДОБАВЬТЕ ЭТО ПОЛЕ

    private String name;
    private String phoneNumber;
    private boolean available;

    @OneToMany(mappedBy = "courier")
    private List<Order> orders;

    // Конструкторы
    public Courier() {
    }

    public Courier(Long id, Long telegramId, String name, String phoneNumber, boolean available, List<Order> orders) {
        this.id = id;
        this.telegramId = telegramId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.available = available;
        this.orders = orders;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTelegramId() { // ДОБАВЬТЕ ЭТОТ ГЕТТЕР
        return telegramId;
    }

    public void setTelegramId(Long telegramId) { // ДОБАВЬТЕ ЭТОТ СЕТТЕР
        this.telegramId = telegramId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    // Builder pattern
    public static CourierBuilder builder() {
        return new CourierBuilder();
    }

    public static class CourierBuilder {
        private Long id;
        private Long telegramId;
        private String name;
        private String phoneNumber;
        private boolean available;
        private List<Order> orders;

        public CourierBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public CourierBuilder telegramId(Long telegramId) { // ДОБАВЬТЕ ЭТОТ МЕТОД
            this.telegramId = telegramId;
            return this;
        }

        public CourierBuilder name(String name) {
            this.name = name;
            return this;
        }

        public CourierBuilder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public CourierBuilder available(boolean available) {
            this.available = available;
            return this;
        }

        public CourierBuilder orders(List<Order> orders) {
            this.orders = orders;
            return this;
        }

        public Courier build() {
            return new Courier(id, telegramId, name, phoneNumber, available, orders);
        }
    }
}