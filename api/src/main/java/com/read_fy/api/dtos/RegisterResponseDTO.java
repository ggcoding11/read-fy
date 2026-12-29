package com.read_fy.api.dtos;

import com.read_fy.api.models.Reading;

import java.util.List;

public record RegisterResponseDTO(
        String fullName,
        String email,
        List<Reading> readings
) {}
