package com.example.secretdeliverybot.repository;

import java.util.List;
import java.util.Optional;

import com.example.secretdeliverybot.model.User;
import com.example.secretdeliverybot.model.enums.Role;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByTelegramId(Long telegramId);
    List<User> findByRolesContaining(Role role);
}
