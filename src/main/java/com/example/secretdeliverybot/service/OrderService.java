package com.example.secretdeliverybot.service;

import java.util.List;
import java.util.Optional;

import com.example.secretdeliverybot.model.Courier;
import com.example.secretdeliverybot.model.Order;
import com.example.secretdeliverybot.model.enums.OrderStatus;
import com.example.secretdeliverybot.repository.OrderRepository;

import org.springframework.stereotype.Service;

@Service
public class OrderService { // Убрали @RequiredArgsConstructor

    private final OrderRepository orderRepository;

    // Добавили конструктор
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Создать новый заказ
    public Order createOrder(Order order) {
        order.setStatus(OrderStatus.NEW);
        return orderRepository.save(order);
    }

    // Назначить курьера на заказ
    public Optional<Order> assignCourier(String uniqueCode, Courier courier) {
        Optional<Order> orderOpt = orderRepository.findByUniqueCode(uniqueCode);
        orderOpt.ifPresent(order -> {
            order.setCourier(courier);
            order.setStatus(OrderStatus.ASSIGNED);
            orderRepository.save(order);
        });
        return orderOpt;
    }
    public List<Order> findOrdersBySenderTelegramId(Long senderTelegramId) {
    return orderRepository.findBySenderTelegramId(senderTelegramId);
 }

    // Обновить статус заказа
    public Optional<Order> updateStatus(String uniqueCode, OrderStatus status) {
        Optional<Order> orderOpt = orderRepository.findByUniqueCode(uniqueCode);
        orderOpt.ifPresent(order -> {
            order.setStatus(status);
            orderRepository.save(order);
        });
        return orderOpt;
    }

    public Optional<Order> findByUniqueCode(String uniqueCode) {
        return orderRepository.findByUniqueCode(uniqueCode);
    }

    public List<Order> findByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status);
    }
}