package com.staycore.staycoreapi.service;

import com.staycore.staycoreapi.dto.request.guests.CreateGuestRequest;
import com.staycore.staycoreapi.dto.response.guests.GuestsResponse;
import com.staycore.staycoreapi.entity.GuestEntity;
import com.staycore.staycoreapi.mapper.GuestMapper;
import com.staycore.staycoreapi.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class GuestService {

    private final GuestRepository guestRepository;
    private final GuestMapper guestMapper;

    public GuestService(GuestRepository guestRepository, GuestMapper guestMapper){
        this.guestMapper = guestMapper;
        this.guestRepository = guestRepository;
    }

    public GuestsResponse create(CreateGuestRequest request) {
        if (guestRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }
        if (guestRepository.existsByDocumentNumber(request.getDocumentNumber())) {
            throw new IllegalArgumentException("Document number already registered");
        }
        GuestEntity entity = guestMapper.toEntity(request);
        entity.setId(UUID.randomUUID());
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return guestMapper.toResponse(guestRepository.save(entity));
    }

    public List<GuestsResponse> findAll() {
        return guestRepository.findAll()
                .stream()
                .map(guestMapper::toResponse)
                .toList();
    }

    public GuestsResponse findById(UUID id) {
        GuestEntity entity = guestRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Guest not found"));
        return guestMapper.toResponse(entity);
    }

    public GuestsResponse update(UUID id, CreateGuestRequest request) {
        GuestEntity entity = guestRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Guest not found"));
        entity.setFirstName(request.getFirstName());
        entity.setLastName(request.getLastName());
        entity.setPhone(request.getPhone());
        entity.setNationality(request.getNationality());
        entity.setUpdatedAt(LocalDateTime.now());
        return guestMapper.toResponse(guestRepository.save(entity));
    }

    public void delete(UUID id) {
        if (!guestRepository.existsById(id)) {
            throw new IllegalArgumentException("Guest not found");
        }
        guestRepository.deleteById(id);
    }
}
