package com.elca.bdp.dto;

import java.util.UUID;

public record PlaceDto(
        UUID id,
        String name,
        UUID countryId) {
}
