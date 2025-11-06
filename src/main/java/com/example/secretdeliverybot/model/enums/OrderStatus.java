package com.example.secretdeliverybot.model.enums;

public enum OrderStatus {
    NEW,          // Создан, но ещё не назначен
    ASSIGNED,     // Назначен курьер
    IN_PROGRESS,  // Курьер доставляет
    DELIVERED,    // Доставлено (видит получатель)
    COMPLETED     // Заказ завершён (уведомление отправителю)
}
