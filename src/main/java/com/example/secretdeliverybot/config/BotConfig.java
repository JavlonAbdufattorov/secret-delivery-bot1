package com.example.secretdeliverybot.config;

import com.example.secretdeliverybot.bot.SecretDeliveryBot;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
public class BotConfig {

    private final SecretDeliveryBot secretDeliveryBot;

    public BotConfig(SecretDeliveryBot secretDeliveryBot) {
        this.secretDeliveryBot = secretDeliveryBot;
    }

    @Bean
    public TelegramBotsApi telegramBotsApi() throws Exception {
        TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
        // регистрируем новый бот
        botsApi.registerBot(secretDeliveryBot);
        return botsApi;
    }
}
