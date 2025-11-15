package com.example.secretdeliverybot.bot.handlers;

import java.util.Optional;

import com.example.secretdeliverybot.model.Order;
import com.example.secretdeliverybot.model.enums.OrderStatus;
import com.example.secretdeliverybot.service.OrderService;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.bots.AbsSender;

@Component
public class OrderStatusHandler {

    private final OrderService orderService;

    public OrderStatusHandler(OrderService orderService) {
        this.orderService = orderService;
    }

    public void handleOrderStatus(CallbackQuery callbackQuery, AbsSender bot) throws Exception {
        String data = callbackQuery.getData();
        Long chatId = callbackQuery.getMessage().getChatId();

        // Извлекаем код заказа из callback data (формат: ORDER_STATUS_SD-123456789)
        String uniqueCode = data.replace("ORDER_STATUS_", "");
        
        Optional<Order> orderOpt = orderService.findByUniqueCode(uniqueCode);
        
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            String statusText = getOrderStatusText(order);
            
            SendMessage msg = SendMessage.builder()
                    .chatId(chatId.toString())
                    .text(statusText)
                    .build();
            bot.execute(msg);
        } else {
            SendMessage msg = SendMessage.builder()
                    .chatId(chatId.toString())
                    .text("❌ Заказ с кодом `" + uniqueCode + "` не найден")
                    .build();
            bot.execute(msg);
        }
    }

    private String getOrderStatusText(Order order) {
        String statusEmoji = getStatusEmoji(order.getStatus());
        String courierInfo = getCourierInfo(order);
        
        return String.format(
            "📦 **Статус заказа**\n\n" +
            "🔢 **Код заказа:** `%s`\n" +
            "%s **Статус:** %s\n" +
            "👤 **Получатель:** %s\n" +
            "🏠 **Адрес:** %s\n" +
            "💌 **Сообщение:** %s\n" +
            "%s" +
            "📅 **Создан:** %s",
            order.getUniqueCode(),
            statusEmoji,
            getStatusText(order.getStatus()),
            order.getRecipientName(),
            order.getRecipientAddress(),
            order.getMessage(),
            courierInfo,
            order.getCreatedAt() != null ? order.getCreatedAt().toLocalDate() : "Не указано"
        );
    }

    private String getStatusEmoji(OrderStatus status) {
        if (status == null) return "❓";
        
        return switch (status) {
            case NEW -> "🆕";
            case ASSIGNED -> "🚚";
            case IN_PROGRESS -> "📦";
            case DELIVERED -> "✅";
            case COMPLETED -> "🏁";
            default -> "❓";
        };
    }

    private String getStatusText(OrderStatus status) {
        if (status == null) return "Неизвестен";
        
        return switch (status) {
            case NEW -> "Новый";
            case ASSIGNED -> "Назначен курьеру";
            case IN_PROGRESS -> "В пути";
            case DELIVERED -> "Доставлен";
            case COMPLETED -> "Завершен";
            default -> "Неизвестен";
        };
    }

    private String getCourierInfo(Order order) {
        if (order.getCourier() != null) {
            return String.format(
                "🚚 **Курьер:** %s\n" +
                "📞 **Телефон:** %s\n",
                order.getCourier().getName(),
                order.getCourier().getPhoneNumber() != null ? order.getCourier().getPhoneNumber() : "Не указан"
            );
        }
        return "🚚 **Курьер:** Ожидает назначения\n";
    }
}