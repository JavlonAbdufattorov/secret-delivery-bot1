package com.example.secretdeliverybot.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.example.secretdeliverybot.model.User;
import com.example.secretdeliverybot.model.enums.Role;
import com.example.secretdeliverybot.repository.UserRepository;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Добавляем роль пользователю (а не заменяем)
    public User addRoleToUser(Long telegramId, String username, Role role) {
        Optional<User> existing = userRepository.findByTelegramId(telegramId);
        
        if (existing.isPresent()) {
            User user = existing.get();
            user.addRole(role);
            return userRepository.save(user);
        } else {
            User user = User.builder()
                    .telegramId(telegramId)
                    .username(username)
                    .role(role) // добавляем первую роль
                    .build();
            return userRepository.save(user);
        }
    }

    // Проверить, есть ли у пользователя роль
    public boolean hasRole(Long telegramId, Role role) {
        return userRepository.findByTelegramId(telegramId)
                .map(user -> user.hasRole(role))
                .orElse(false);
    }

    // Получить все роли пользователя
    public Set<Role> getUserRoles(Long telegramId) {
        return userRepository.findByTelegramId(telegramId)
                .map(User::getRoles)
                .orElse(Set.of());
    }

    public Optional<User> findByTelegramId(Long telegramId) {
        return userRepository.findByTelegramId(telegramId);
    }

    public List<User> findByRole(Role role) {
        return userRepository.findByRolesContaining(role);
    }
}