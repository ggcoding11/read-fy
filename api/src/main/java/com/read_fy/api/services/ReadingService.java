package com.read_fy.api.services;

import com.read_fy.api.models.Reading;
import com.read_fy.api.models.User;
import com.read_fy.api.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReadingService {
    @Autowired
    UserRepository userRepository;

    public void create(Long userId, String bookId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));

        Reading reading = new Reading();

        reading.setBookId(bookId);
        reading.setUser(user);
        reading.setLastPageRead(0);
        reading.setTotalTimeRead(0);
        reading.setGenre("Nenhum");

        user.getReadings().add(reading);

        userRepository.save(user);
    }
}
