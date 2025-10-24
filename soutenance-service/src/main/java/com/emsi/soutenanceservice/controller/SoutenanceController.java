package com.emsi.soutenanceservice.controller;

import com.emsi.soutenanceservice.dto.*;
import com.emsi.soutenanceservice.service.SoutenanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/soutenances")
@RequiredArgsConstructor
public class SoutenanceController {

    private final SoutenanceService service;

    @GetMapping
    public ResponseEntity<List<SoutenanceDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SoutenanceDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<SoutenanceDTO> create(@RequestBody SoutenanceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}/valider")
    public ResponseEntity<SoutenanceDTO> valider(@PathVariable Long id) {
        return ResponseEntity.ok(service.valider(id));
    }

    @PutMapping("/{id}/planifier")
    public ResponseEntity<SoutenanceDTO> planifier(
            @PathVariable Long id,
            @RequestBody PlanifierSoutenanceRequest request) {
        return ResponseEntity.ok(service.planifier(id, request));
    }
}