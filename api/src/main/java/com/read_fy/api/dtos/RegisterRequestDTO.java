package com.read_fy.api.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequestDTO(
        @NotBlank String fullName,
        @NotBlank String password,
        @NotBlank @Email String email
) {
}
