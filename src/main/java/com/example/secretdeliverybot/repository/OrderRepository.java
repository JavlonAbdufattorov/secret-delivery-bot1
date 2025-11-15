package com.example.secretdeliverybot.repository;

import java.util.List;
import java.util.Optional;

import com.example.secretdeliverybot.model.Order;
import com.example.secretdeliverybot.model.enums.OrderStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Найти заказ по уникальному коду
    Optional<Order> findByUniqueCode(String uniqueCode);

    // Найти все заказы по статусу
    List<Order> findByStatus(OrderStatus status);

    // Найти все заказы, закрепленные за курьером
    List<Order> findByCourierId(Long courierId);
    List<Order> findBySenderTelegramId(Long senderTelegramId);
}
