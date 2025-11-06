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

    public StartHandler(UserService userService) {
        this.userService = userService;
    }

    public void handleUpdate(Update update, AbsSender bot) throws Exception {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String text = update.getMessage().getText();
            Long chatId = update.getMessage().getChatId();

            if ("/start".equals(text)) {
                SendMessage msg = SendMessage.builder()
                        .chatId(chatId.toString())
                        .text("👋 Привет! Выберите свою роль (можно выбрать несколько):")
                        .replyMarkup(KeyboardFactory.getRoleKeyboard())
                        .build();
                bot.execute(msg);
            }
        } else if (update.hasCallbackQuery()) {
            handleCallback(update.getCallbackQuery(), bot);
        }
    }

    private void handleCallback(CallbackQuery callbackQuery, AbsSender bot) throws Exception {
        String data = callbackQuery.getData();
        Long chatId = callbackQuery.getMessage().getChatId();
        String username = callbackQuery.getFrom().getUserName();

        Role role = null;

        switch (data) {
            case "ROLE_SENDER" -> role = Role.SENDER;
            case "ROLE_COURIER" -> role = Role.COURIER;
            case "ROLE_RECEIVER" -> role = Role.RECEIVER;
        }

        if (role != null) {
            // Добавляем роль, а не заменяем
            User user = userService.addRoleToUser(chatId, username, role);
            
            Set<Role> userRoles = user.getRoles();
            String rolesText = userRoles.stream()
                    .map(Role::toString)
                    .collect(Collectors.joining(", "));
            
            SendMessage msg = SendMessage.builder()
                    .chatId(chatId.toString())
                    .text("✅ Роль " + role + " добавлена! Ваши роли: " + rolesText)
                    .build();
            bot.execute(msg);
        }
    }
}