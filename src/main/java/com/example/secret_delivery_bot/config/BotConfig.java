package com.example.secret_delivery_bot.config;

import com.example.secret_delivery_bot.bot.SecretDeliveryBot;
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
        botsApi.registerBot(secretDeliveryBot);
        return botsApi;
    }
}
