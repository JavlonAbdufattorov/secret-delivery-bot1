package com.example.secretdeliverybot.bot.keyboards;

import java.util.ArrayList;
import java.util.List;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

public class KeyboardFactory {

    // Кнопки выбора роли
    public static InlineKeyboardMarkup getRoleKeyboard() {
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        row1.add(InlineKeyboardButton.builder().text("📦 Отправитель").callbackData("ROLE_SENDER").build());
        
        List<InlineKeyboardButton> row2 = new ArrayList<>();
        row2.add(InlineKeyboardButton.builder().text("🚚 Курьер").callbackData("ROLE_COURIER").build());
        row2.add(InlineKeyboardButton.builder().text("📫 Получатель").callbackData("ROLE_RECEIVER").build());

        rows.add(row1);
        rows.add(row2);
        markup.setKeyboard(rows);
        return markup;
    }

    // Главное меню для отправителя
    public static InlineKeyboardMarkup getSenderMainMenu() {
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        row1.add(InlineKeyboardButton.builder()
                .text("📦 Создать заказ")
                .callbackData("CREATE_ORDER")
                .build());

        List<InlineKeyboardButton> row2 = new ArrayList<>();
        row2.add(InlineKeyboardButton.builder()
                .text("📊 Мои заказы")
                .callbackData("MY_ORDERS")
                .build());

        rows.add(row1);
        rows.add(row2);
        markup.setKeyboard(rows);
        return markup;
    }

    // Главное меню с кнопкой "Новый заказ"
    public static InlineKeyboardMarkup getMainMenuKeyboard() {
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        row1.add(InlineKeyboardButton.builder()
                .text("📦 Новый заказ")
                .callbackData("CREATE_ORDER")
                .build());

        List<InlineKeyboardButton> row2 = new ArrayList<>();
        row2.add(InlineKeyboardButton.builder()
                .text("📊 Мои заказы")
                .callbackData("MY_ORDERS")
                .build());

        List<InlineKeyboardButton> row3 = new ArrayList<>();
        row3.add(InlineKeyboardButton.builder()
                .text("🔍 Проверить статус")
                .callbackData("CHECK_STATUS")
                .build());

        rows.add(row1);
        rows.add(row2);
        rows.add(row3);
        markup.setKeyboard(rows);
        return markup;
    }

    // Кнопка "Главное меню" (одиночная)
    public static InlineKeyboardMarkup getBackToMainMenuKeyboard() {
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        row.add(InlineKeyboardButton.builder()
                .text("🏠 Главное меню")
                .callbackData("MAIN_MENU")
                .build());

        rows.add(row);
        markup.setKeyboard(rows);
        return markup;
    }

    // Кнопка подтверждения создания заказа
    public static InlineKeyboardMarkup getConfirmOrderKeyboard(String uniqueCode) {
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        
        List<InlineKeyboardButton> row1 = new ArrayList<>();
        row1.add(InlineKeyboardButton.builder()
                .text("🔍 Посмотреть статус")
                .callbackData("ORDER_STATUS_" + uniqueCode)
                .build());
        
        List<InlineKeyboardButton> row2 = new ArrayList<>();
        row2.add(InlineKeyboardButton.builder()
                .text("📦 Новый заказ")
                .callbackData("CREATE_ORDER")
                .build());

        List<InlineKeyboardButton> row3 = new ArrayList<>();
        row3.add(InlineKeyboardButton.builder()
                .text("🏠 Главное меню")
                .callbackData("MAIN_MENU")
                .build());

        rows.add(row1);
        rows.add(row2);
        rows.add(row3);
        markup.setKeyboard(rows);
        return markup;
    }

    // Кнопка отмены в процессе создания заказа
    public static InlineKeyboardMarkup getCancelKeyboard() {
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        row.add(InlineKeyboardButton.builder()
                .text("❌ Отмена")
                .callbackData("CANCEL_ORDER_CREATION")
                .build());

        rows.add(row);
        markup.setKeyboard(rows);
        return markup;
    }

    // Кнопка отмены в процессе создания заказа (альтернативное название)
    public static InlineKeyboardMarkup getOrderCreationStepKeyboard() {
        return getCancelKeyboard(); // Используем тот же метод
    }

    // Вспомогательный метод для получения эмодзи статуса
    private static String getStatusEmoji(com.example.secretdeliverybot.model.enums.OrderStatus status) {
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
}