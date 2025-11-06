package com.example.secretdeliverybot.bot.keyboards;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.ArrayList;
import java.util.List;

public class KeyboardFactory {

    // Кнопки выбора роли
    public static InlineKeyboardMarkup getRoleKeyboard() {
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        row.add(InlineKeyboardButton.builder().text("Отправитель").callbackData("ROLE_SENDER").build());
        row.add(InlineKeyboardButton.builder().text("Курьер").callbackData("ROLE_COURIER").build());
        row.add(InlineKeyboardButton.builder().text("Получатель").callbackData("ROLE_RECEIVER").build());

        rows.add(row);
        markup.setKeyboard(rows);
        return markup;
    }

    // Кнопка подтверждения создания заказа
    public static InlineKeyboardMarkup getConfirmOrderKeyboard(String uniqueCode) {
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();
        row.add(InlineKeyboardButton.builder()
                .text("Посмотреть статус")
                .callbackData("ORDER_STATUS_" + uniqueCode)
                .build());
        rows.add(row);
        markup.setKeyboard(rows);
        return markup;
    }
}
