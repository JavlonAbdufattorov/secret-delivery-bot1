package com.example.secretdeliverybot.bot.handlers;

import java.util.Set;
import java.util.stream.Collectors;

import com.example.secretdeliverybot.bot.keyboards.KeyboardFactory;
import com.example.secretdeliverybot.model.User;
import com.example.secretdeliverybot.model.enums.Role;
import com.example.secretdeliverybot.service.UserService;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.bots.AbsSender;

@Component
public class StartHandler {

    private final UserService userService;
    private final OrderHandler orderHandler;
    private final OrderStatusHandler orderStatusHandler;

    public StartHandler(UserService userService, OrderHandler orderHandler, OrderStatusHandler orderStatusHandler) {
        this.userService = userService;
        this.orderHandler = orderHandler;
        this.orderStatusHandler = orderStatusHandler;
    }

    public void handleUpdate(Update update, AbsSender bot) throws Exception {
        if (update.hasMessage() && update.getMessage().hasText()) {
            handleMessage(update, bot);
        } else if (update.hasCallbackQuery()) {
            handleCallback(update.getCallbackQuery(), bot);
        }
    }

    private void handleMessage(Update update, AbsSender bot) throws Exception {
        String text = update.getMessage().getText();
        Long chatId = update.getMessage().getChatId();

        if ("/start".equals(text)) {
            showMainMenu(chatId, bot);
        } else if ("/cancel".equals(text)) {
            handleCancelCommand(chatId, bot);
        } else if (text.startsWith("/status")) {
            handleStatusCommand(text, chatId, bot);
        } else {
            // Если пользователь уже начал создавать заказ
            orderHandler.handleOrderCreation(update, bot);
        }
    }

    // Показываем главное меню
    private void showMainMenu(Long chatId, AbsSender bot) throws Exception {
        SendMessage msg = SendMessage.builder()
                .chatId(chatId.toString())
                .text("🏠 Главное меню\n\nВыберите действие:")
                .replyMarkup(KeyboardFactory.getMainMenuKeyboard())
                .build();
        bot.execute(msg);
    }

    private void handleCancelCommand(Long chatId, AbsSender bot) throws Exception {
        if (orderHandler.isUserCreatingOrder(chatId)) {
            // Если пользователь создает заказ - отменяем
            SendMessage msg = SendMessage.builder()
                    .chatId(chatId.toString())
                    .text("❌ Создание заказа отменено.")
                    .replyMarkup(KeyboardFactory.getMainMenuKeyboard())
                    .build();
            bot.execute(msg);
            
            // Очищаем временные данные
            orderHandler.cancelOrderCreation(chatId);
        } else {
            SendMessage msg = SendMessage.builder()
                    .chatId(chatId.toString())
                    .text("ℹ️ Нет активного процесса создания заказа для отмены.")
                    .replyMarkup(KeyboardFactory.getMainMenuKeyboard())
                    .build();
            bot.execute(msg);
        }
    }

    private void handleStatusCommand(String text, Long chatId, AbsSender bot) throws Exception {
        String[] parts = text.split(" ");
        if (parts.length == 2) {
            String uniqueCode = parts[1];
            // Здесь можно добавить логику для проверки статуса по команде /status
            SendMessage msg = SendMessage.builder()
                    .chatId(chatId.toString())
                    .text("Используйте кнопку 'Проверить статус' для проверки статуса заказа")
                    .replyMarkup(KeyboardFactory.getMainMenuKeyboard())
                    .build();
            bot.execute(msg);
        } else {
            SendMessage msg = SendMessage.builder()
                    .chatId(chatId.toString())
                    .text("Использование: /status <код_заказа>")
                    .replyMarkup(KeyboardFactory.getMainMenuKeyboard())
                    .build();
            bot.execute(msg);
        }
    }

    private void showRoleSelection(Long chatId, AbsSender bot) throws Exception {
        SendMessage msg = SendMessage.builder()
                .chatId(chatId.toString())
                .text("👋 Привет! Выберите свою роль (можно выбрать несколько):")
                .replyMarkup(KeyboardFactory.getRoleKeyboard())
                .build();
        bot.execute(msg);
    }

    private void handleCallback(CallbackQuery callbackQuery, AbsSender bot) throws Exception {
        String data = callbackQuery.getData();
        Long chatId = callbackQuery.getMessage().getChatId();
        String username = callbackQuery.getFrom().getUserName();

        if (data.startsWith("ROLE_")) {
            handleRoleSelection(data, chatId, username, callbackQuery, bot);
        } else if (data.startsWith("ORDER_STATUS_")) {
            // Обработка просмотра статуса заказа
            orderStatusHandler.handleOrderStatus(callbackQuery, bot);
        } else if (data.equals("CANCEL_ORDER_CREATION")) {
            // Обработка отмены создания заказа
            orderHandler.handleCancelOrderCreation(chatId, callbackQuery, bot);
        } else if (data.equals("CREATE_ORDER")) {
            // Обработка создания нового заказа
            handleCreateOrder(chatId, callbackQuery, bot);
        } else if (data.equals("MAIN_MENU")) {
            // Обработка возврата в главное меню
            showMainMenu(chatId, bot);
        } else if (data.equals("MY_ORDERS")) {
            // Обработка просмотра моих заказов
            handleMyOrders(chatId, bot);
        } else if (data.equals("CHECK_STATUS")) {
            // Обработка проверки статуса
            handleCheckStatus(chatId, bot);
        }
    }

    // Обработка создания нового заказа
    private void handleCreateOrder(Long chatId, CallbackQuery callbackQuery, AbsSender bot) throws Exception {
        // Проверяем, есть ли у пользователя роль отправителя
        if (userService.hasRole(chatId, Role.SENDER)) {
            // Начинаем процесс создания заказа
            orderHandler.handleSenderStart(chatId, callbackQuery, bot);
        } else {
            // Если нет роли отправителя, предлагаем выбрать роль
            SendMessage msg = SendMessage.builder()
                    .chatId(chatId.toString())
                    .text("❌ Для создания заказа нужно иметь роль Отправителя.\n\nВыберите роль:")
                    .replyMarkup(KeyboardFactory.getRoleKeyboard())
                    .build();
            bot.execute(msg);
        }
    }

    // Обработка просмотра моих заказов
    private void handleMyOrders(Long chatId, AbsSender bot) throws Exception {
        // TODO: Реализовать логику получения списка заказов пользователя
        SendMessage msg = SendMessage.builder()
                .chatId(chatId.toString())
                .text("📊 Функция 'Мои заказы' в разработке...")
                .replyMarkup(KeyboardFactory.getBackToMainMenuKeyboard())
                .build();
        bot.execute(msg);
    }

    // Обработка проверки статуса
    private void handleCheckStatus(Long chatId, AbsSender bot) throws Exception {
        SendMessage msg = SendMessage.builder()
                .chatId(chatId.toString())
                .text("🔍 Для проверки статуса заказа введите код заказа в формате:\n\n/status SD-123456789")
                .replyMarkup(KeyboardFactory.getBackToMainMenuKeyboard())
                .build();
        bot.execute(msg);
    }

    private void handleRoleSelection(String data, Long chatId, String username, 
                                   CallbackQuery callbackQuery, AbsSender bot) throws Exception {
        Role role = null;

        switch (data) {
            case "ROLE_SENDER" -> {
                role = Role.SENDER;
                // Если выбрана роль отправителя - добавляем роль и показываем главное меню
                userService.addRoleToUser(chatId, username, role);
                showMainMenu(chatId, bot);
                return;
            }
            case "ROLE_COURIER" -> role = Role.COURIER;
            case "ROLE_RECEIVER" -> role = Role.RECEIVER;
        }

        if (role != null) {
            // Добавляем роль для других ролей (курьер, получатель)
            User user = userService.addRoleToUser(chatId, username, role);
            
            Set<Role> userRoles = user.getRoles();
            String rolesText = userRoles.stream()
                    .map(Role::toString)
                    .collect(Collectors.joining(", "));
            
            SendMessage msg = SendMessage.builder()
                    .chatId(chatId.toString())
                    .text("✅ Роль " + role + " добавлена! Ваши роли: " + rolesText)
                    .replyMarkup(KeyboardFactory.getMainMenuKeyboard())
                    .build();
            bot.execute(msg);
        }
    }
}