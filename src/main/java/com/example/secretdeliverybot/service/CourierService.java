package com.example.secretdeliverybot.service;

import java.util.List;
import java.util.Optional;

import com.example.secretdeliverybot.model.Courier;
import com.example.secretdeliverybot.repository.CourierRepository;

import org.springframework.stereotype.Service;

@Service
public class CourierService { // Убрали @RequiredArgsConstructor

    private final CourierRepository courierRepository;

    // Добавили конструктор
    public CourierService(CourierRepository courierRepository) {
        this.courierRepository = courierRepository;
    }

    public List<Courier> getAllCouriers() {
        return courierRepository.findAll();
    }

    public Optional<Courier> findAvailableCourierByTelegramId(Long telegramId) {
    // Замените на логику, которая подходит для вашего приложения
    // Например, найти по id или другим полям
    return courierRepository.findById(telegramId).filter(Courier::isAvailable);
}

    public Courier saveCourier(Courier courier) {
        return courierRepository.save(courier);
    }

    public void setAvailability(Long courierId, boolean available) {
        courierRepository.findById(courierId).ifPresent(c -> {
            c.setAvailable(available);
            courierRepository.save(c);
        });
    }
}