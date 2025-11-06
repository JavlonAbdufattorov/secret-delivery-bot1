package com.example.secretdeliverybot.repository;

import java.util.List;
import java.util.Optional;

import com.example.secretdeliverybot.model.Courier;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourierRepository extends JpaRepository<Courier, Long> {
    
    // Удалите этот метод или замените на:
    List<Courier> findByAvailableTrue();
    
    // Или если нужно искать по id, то:
    Optional<Courier> findByIdAndAvailableTrue(Long id);
}