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

        List<Reading> readings = user.getReadings();

        r.add(bookId);

        user.setBooks(bookList);

        userRepository.save(user);
    }
}
