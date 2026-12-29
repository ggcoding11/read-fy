package com.read_fy.api.services;

import com.read_fy.api.exceptions.ResourceNotFound;
import com.read_fy.api.models.Reading;
import com.read_fy.api.models.User;
import com.read_fy.api.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class ReadingService {
    private final UserRepository userRepository;

    public ReadingService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void create(Long userId, String bookId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFound("Usuário com esse id não foi encontrado!"));

        Reading reading = new Reading(
                bookId, 0, 0.0, user
        );

        user.getReadings().add(reading);

        userRepository.save(user);
    }
}
