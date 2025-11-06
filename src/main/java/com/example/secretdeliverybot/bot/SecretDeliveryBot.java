package com.example.secretdeliverybot.bot;

import com.example.secretdeliverybot.bot.handlers.StartHandler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class SecretDeliveryBot extends TelegramLongPollingBot { // Убрали @RequiredArgsConstructor

    @Value("${telegram.bot.username}")
    private String botUsername;

    @Value("${telegram.bot.token}")
    private String botToken;

    @Autowired
    private StartHandler startHandler;

    // Конструктор (можно оставить пустым или добавить нужные зависимости)
    public SecretDeliveryBot() {
        // Пустой конструктор
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        try {
            startHandler.handleUpdate(update, this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}