package com.example.scheduling_system.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.scheduling_system.dto.SchedulingCreateRequest;
import com.example.scheduling_system.dto.SchedulingResponse;
import com.example.scheduling_system.dto.SchedulingUpdateRequest;
import com.example.scheduling_system.service.SchedulingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/scheduling")

public class SchedulingController {
    private final SchedulingService schedulingService;

    public SchedulingController(SchedulingService schedulingService) {
        this.schedulingService = schedulingService;
    }

    @PostMapping
    public SchedulingResponse create(@Valid @RequestBody SchedulingCreateRequest request) {
        return schedulingService.create(request);
    }

    @GetMapping
    public List<SchedulingResponse> listSchedulings() {
        return schedulingService.listSchedulings();
    }

    @PutMapping("/{id}")
    public SchedulingResponse update(@PathVariable Long id, @Valid @RequestBody SchedulingUpdateRequest request) {
        return schedulingService.update(id, request);
    }

    @GetMapping("/{id}")
    public SchedulingResponse searchById(@PathVariable Long id) {
        return schedulingService.searchById(id);
    }

    @PutMapping("/{id}/cancel")
    public SchedulingResponse cancel(@PathVariable Long id) {
        return schedulingService.cancel(id);
    }

    @PutMapping("/{id}/complete")
    public SchedulingResponse complete(@PathVariable Long id) {
        return schedulingService.complete(id);
    }
}
