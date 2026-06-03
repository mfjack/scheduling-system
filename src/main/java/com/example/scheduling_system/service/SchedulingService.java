package com.example.scheduling_system.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.scheduling_system.dto.SchedulingCreateRequest;
import com.example.scheduling_system.dto.SchedulingResponse;
import com.example.scheduling_system.dto.SchedulingUpdateRequest;
import com.example.scheduling_system.mapper.SchedulingMapper;
import com.example.scheduling_system.model.Scheduling;
import com.example.scheduling_system.model.StatusScheduling;
import com.example.scheduling_system.repository.SchedulingRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Service
public class SchedulingService {
    private final SchedulingRepository schedulingRepository;

    public SchedulingService(SchedulingRepository schedulingRepository) {
        this.schedulingRepository = schedulingRepository;
    }

    @Transactional
    public SchedulingResponse create(@Valid SchedulingCreateRequest request) {

        validateRange(request.startDate(), request.endDate());
        checkConflict(request.user(), request.startDate(), request.endDate(), null);

        Scheduling schedulingEntity = SchedulingMapper.toEntity(request);
        schedulingEntity = schedulingRepository.save(schedulingEntity);
        return SchedulingMapper.toResponse(schedulingEntity);
    }

    @Transactional
    public SchedulingResponse update(Long id, @Valid SchedulingUpdateRequest request) {
        Scheduling schedulingEntity = schedulingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado."));

        validateRange(request.startDate(), request.endDate());
        checkConflict(schedulingEntity.getUser(), request.startDate(), request.endDate(), schedulingEntity.getId());

        schedulingEntity = schedulingRepository.save(schedulingEntity);
        return SchedulingMapper.toResponse(schedulingEntity);
    }

    @Transactional
    public SchedulingResponse cancel(Long id) {
        Scheduling schedulingEntity = schedulingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento cancelado."));
        schedulingEntity.setStatus(StatusScheduling.CANCELADO);
        schedulingEntity = schedulingRepository.save(schedulingEntity);
        return SchedulingMapper.toResponse(schedulingEntity);
    }

    @Transactional
    public SchedulingResponse complete(Long id) {
        Scheduling schedulingEntity = schedulingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento concluído."));
        schedulingEntity.setStatus(StatusScheduling.CONCLUIDO);
        schedulingEntity = schedulingRepository.save(schedulingEntity);
        return SchedulingMapper.toResponse(schedulingEntity);
    }

    @Transactional
    public SchedulingResponse searchById(Long id) {
        Scheduling schedulingEntity = schedulingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado."));
        return SchedulingMapper.toResponse(schedulingEntity);
    }

    @Transactional
    public List<SchedulingResponse> listSchedulings() {
        return schedulingRepository.findAll().stream()
                .map(SchedulingMapper::toResponse)
                .toList();
    }

    private void validateRange(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null || !start.isBefore(end)) {
            throw new IllegalArgumentException("Data ínicio deve ser antes da data fim.");
        }
    }

    private void checkConflict(String user, LocalDateTime start, LocalDateTime end, Long ignoreId) {
        if (schedulingRepository.existsConflict(user, start, end, ignoreId)) {
            throw new IllegalStateException("Já existe um agendamento nesse período.");
        }
    }
}
