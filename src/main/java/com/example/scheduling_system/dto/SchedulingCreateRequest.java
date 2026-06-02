package com.example.scheduling_system.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SchedulingCreateRequest(
    @NotBlank @Size(max = 120) String title,
    @Size(max = 4000) String description,
    @NotNull LocalDateTime startDate,
    @NotNull LocalDateTime endDate,
    @NotBlank @Size(max = 80) String user) {
}
