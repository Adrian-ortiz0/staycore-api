package com.staycore.staycoreapi.mapper;

import com.staycore.staycoreapi.dto.request.guests.CreateGuestRequest;
import com.staycore.staycoreapi.dto.response.guests.GuestsResponse;
import com.staycore.staycoreapi.entity.GuestEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GuestMapper {
    GuestEntity toEntity(CreateGuestRequest request);
    GuestsResponse toResponse(GuestEntity entity);
}
