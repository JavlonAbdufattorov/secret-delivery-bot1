package com.example.secretdeliverybot.bot.handlers;

import java.util.HashMap;
import java.util.Map;

import com.example.secretdeliverybot.bot.keyboards.KeyboardFactory;
import com.example.secretdeliverybot.model.Order;
import com.example.secretdeliverybot.service.OrderService;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.bots.AbsSender;

@Component
public class OrderHandler {

    private final OrderService orderService;
    
    // Временное хранилище для данных формы (в продакшене используйте БД)
    private final Map<Long, OrderFormData> orderFormData = new HashMap<>();

    public OrderHandler(OrderService orderService) {
        this.orderService = orderService;
    }

    public void handleSenderStart(Long chatId, CallbackQuery callbackQuery, AbsSender bot) throws Exception {
        // Удаляем предыдущее сообщение с выбором ролей
        DeleteMessage deleteMessage = DeleteMessage.builder()
                .chatId(chatId.toString())
                .messageId(callbackQuery.getMessage().getMessageId())
                .build();
        bot.execute(deleteMessage);

        // Начинаем процесс создания заказа
        orderFormData.put(chatId, new OrderFormData());
        
        SendMessage msg = SendMessage.builder()
                .chatId(chatId.toString())
                .text("📦 Оформление заказа\n\nВведите имя получателя:")
                .replyMarkup(KeyboardFactory.getOrderCreationStepKeyboard())
                .build();
        bot.execute(msg);
    }

    public void handleOrderCreation(Update update, AbsSender bot) throws Exception {
        Long chatId = update.getMessage().getChatId();
        String text = update.getMessage().getText();
        OrderFormData formData = orderFormData.get(chatId);

        if (formData == null) return;

        switch (formData.getStep()) {
            case 0 -> {
                // Шаг 1: Имя получателя
                formData.setRecipientName(text);
                formData.setStep(1);
                SendMessage msg = SendMessage.builder()
                        .chatId(chatId.toString())
                        .text("🏠 Введите адрес получателя:")
                        .replyMarkup(KeyboardFactory.getOrderCreationStepKeyboard())
                        .build();
                bot.execute(msg);
            }
            case 1 -> {
                // Шаг 2: Адрес получателя
                formData.setRecipientAddress(text);
                formData.setStep(2);
                SendMessage msg = SendMessage.builder()
                        .chatId(chatId.toString())
                        .text("💌 Введите сообщение для получателя:")
                        .replyMarkup(KeyboardFactory.getOrderCreationStepKeyboard())
                        .build();
                bot.execute(msg);
            }
            case 2 -> {
                // Шаг 3: Сообщение
                formData.setMessage(text);
                formData.setStep(3);
                
                // Создаем уникальный код заказа
                String uniqueCode = "SD-" + System.currentTimeMillis();
                formData.setUniqueCode(uniqueCode);
                
                // Показываем подтверждение
                String confirmationText = String.format(
                    "✅ Заказ оформлен!\n\n" +
                    "📋 Детали заказа:\n" +
                    "👤 Получатель: %s\n" +
                    "🏠 Адрес: %s\n" +
                    "💌 Сообщение: %s\n" +
                    "🔢 Код заказа: %s\n\n" +
                    "Сохраните код заказа для отслеживания!",
                    formData.getRecipientName(),
                    formData.getRecipientAddress(),
                    formData.getMessage(),
                    uniqueCode
                );
                
                SendMessage msg = SendMessage.builder()
                        .chatId(chatId.toString())
                        .text(confirmationText)
                        .replyMarkup(KeyboardFactory.getConfirmOrderKeyboard(uniqueCode))
                        .build();
                bot.execute(msg);
                
                // Сохраняем заказ в БД
                Order order = Order.builder()
                        .uniqueCode(uniqueCode)
                        .recipientName(formData.getRecipientName())
                        .recipientAddress(formData.getRecipientAddress())
                        .message(formData.getMessage())
                        .senderTelegramId(chatId)
                        .build();
                orderService.createOrder(order);
                
                // Очищаем временные данные
                orderFormData.remove(chatId);
            }
        }
    }

    // Метод для обработки отмены создания заказа
    public void handleCancelOrderCreation(Long chatId, CallbackQuery callbackQuery, AbsSender bot) throws Exception {
        // Удаляем сообщение с процессом создания заказа
        DeleteMessage deleteMessage = DeleteMessage.builder()
                .chatId(chatId.toString())
                .messageId(callbackQuery.getMessage().getMessageId())
                .build();
        bot.execute(deleteMessage);

        // Очищаем временные данные
        orderFormData.remove(chatId);
        
        // Показываем сообщение об отмене
        SendMessage msg = SendMessage.builder()
                .chatId(chatId.toString())
                .text("❌ Создание заказа отменено.\n\nИспользуйте /start для начала работы.")
                .replyMarkup(KeyboardFactory.getMainMenuKeyboard())
                .build();
        bot.execute(msg);
    }

    // Проверяем, находится ли пользователь в процессе создания заказа
    public boolean isUserCreatingOrder(Long chatId) {
        return orderFormData.containsKey(chatId);
    }

    // Метод для отмены создания заказа по команде
    public void cancelOrderCreation(Long chatId) {
        orderFormData.remove(chatId);
    }

    // Вспомогательный класс для хранения данных формы
    private static class OrderFormData {
        private int step = 0;
        private String recipientName;
        private String recipientAddress;
        private String message;
        private String uniqueCode;

        // Геттеры и сеттеры
        public int getStep() { return step; }
        public void setStep(int step) { this.step = step; }
        public String getRecipientName() { return recipientName; }
        public void setRecipientName(String recipientName) { this.recipientName = recipientName; }
        public String getRecipientAddress() { return recipientAddress; }
        public void setRecipientAddress(String recipientAddress) { this.recipientAddress = recipientAddress; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public String getUniqueCode() { return uniqueCode; }
        public void setUniqueCode(String uniqueCode) { this.uniqueCode = uniqueCode; }
    }
}