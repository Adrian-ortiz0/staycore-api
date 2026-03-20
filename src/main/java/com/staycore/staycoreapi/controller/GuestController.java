package com.staycore.staycoreapi.controller;

import com.staycore.staycoreapi.dto.request.guests.CreateGuestRequest;
import com.staycore.staycoreapi.dto.response.guests.GuestsResponse;
import com.staycore.staycoreapi.service.GuestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/guests")
public class GuestController {

    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    @PostMapping
    public ResponseEntity<GuestsResponse> create(@Valid @RequestBody CreateGuestRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(guestService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<GuestsResponse>> findAll() {
        return ResponseEntity.ok(guestService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GuestsResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(guestService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GuestsResponse> update(@PathVariable UUID id, @Valid @RequestBody CreateGuestRequest request) {
        return ResponseEntity.ok(guestService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        guestService.delete(id);
        return ResponseEntity.noContent().build();
    }
}