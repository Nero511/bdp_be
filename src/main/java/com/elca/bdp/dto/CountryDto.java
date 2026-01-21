package com.elca.bdp.dto;

import java.util.UUID;

public record CountryDto(
        UUID id,
        String code,
        String name) {
}
