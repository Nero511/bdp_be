package com.elca.bdp.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record JourneyResponse(
        UUID id,
        String name,
        String description,
        UUID countryId,
        UUID placeId,
        UUID currencyId,
        LocalDate fromDate,
        LocalDate toDate,
        Long amount,
        Integer durationDay,
        Integer durationNight,
        String status,
        String imageUrl,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {
}
