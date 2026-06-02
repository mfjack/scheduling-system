package com.example.scheduling_system.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

public record SchedulingUpdateRequest(
                @Size(max = 120) String title,
                @Size(max = 4000) String description,
                LocalDateTime startDate,
                LocalDateTime endDate) {
}
