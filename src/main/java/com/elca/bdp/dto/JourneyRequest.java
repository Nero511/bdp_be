package com.elca.bdp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

public record JourneyRequest(

        @NotBlank(message = "Name is required") @Size(max = 255, message = "Name must not exceed 255 characters") String name,

        String description,

        @NotNull(message = "Country ID is required") UUID countryId,

        UUID placeId,

        @NotNull(message = "Currency ID is required") UUID currencyId,

        LocalDate fromDate,

        LocalDate toDate,

        Long amount,

        Integer durationDay,

        Integer durationNight,

        @Size(max = 50, message = "Status must not exceed 50 characters") String status,

        String imageUrl) {
}
