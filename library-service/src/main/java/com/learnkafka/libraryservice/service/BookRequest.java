package com.learnkafka.libraryservice.service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookRequest(
        @NotBlank String title,
        @NotBlank String isbn,
        @NotNull Long authorId
) {}
