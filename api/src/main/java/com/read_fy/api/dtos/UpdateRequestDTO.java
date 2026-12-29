package com.read_fy.api.dtos;

import com.read_fy.api.models.Reading;

import java.util.List;

public record UpdateRequestDTO(
        String fullName,
        String email,
        String password,
        List<Reading> readings
) {}
