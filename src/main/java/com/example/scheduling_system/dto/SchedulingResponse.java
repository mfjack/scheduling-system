package com.example.scheduling_system.dto;

import java.time.LocalDateTime;

import com.example.scheduling_system.model.StatusScheduling;

public record SchedulingResponse(
                Long id,
                String title,
                String description,
                LocalDateTime startDate,
                LocalDateTime endDate,
                StatusScheduling status,
                String user,
                LocalDateTime createdAt,
                LocalDateTime updatedAt) {
}