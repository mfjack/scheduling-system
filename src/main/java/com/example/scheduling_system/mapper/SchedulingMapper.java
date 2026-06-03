package com.example.scheduling_system.mapper;

import java.time.LocalDateTime;

import com.example.scheduling_system.dto.SchedulingCreateRequest;
import com.example.scheduling_system.dto.SchedulingResponse;
import com.example.scheduling_system.model.Scheduling;
import com.example.scheduling_system.model.StatusScheduling;

public class SchedulingMapper {
    public static Scheduling toEntity(SchedulingCreateRequest req) {
        return Scheduling.builder()
                .title(req.title())
                .description(req.description())
                .startDate(req.startDate())
                .endDate(req.endDate())
                .status(StatusScheduling.AGENDADO)
                .user(req.user())
                .createdAt(LocalDateTime.now())
                .updateAt(LocalDateTime.now())
                .build();
    }

    public static void merge(Scheduling entity, SchedulingCreateRequest req) {
        if (req.title() != null) {
            entity.setTitle(req.title());
        }
        if (req.description() != null) {
            entity.setDescription(req.description());
        }
        if (req.startDate() != null) {
            entity.setStartDate(req.startDate());
        }
        if (req.endDate() != null) {
            entity.setEndDate(req.endDate());
        }
    }

    public static SchedulingResponse toResponse(Scheduling scheduling) {
        return new SchedulingResponse(
                scheduling.getId(),
                scheduling.getTitle(),
                scheduling.getDescription(),
                scheduling.getStartDate(),
                scheduling.getEndDate(),
                scheduling.getStatus(),
                scheduling.getUser(),
                scheduling.getCreatedAt(),
                scheduling.getUpdateAt());
    }
}
