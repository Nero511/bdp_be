package com.elca.bdp.dto;

import java.util.UUID;

public record CurrencyDto(
        UUID id,
        String code,
        String name) {
}
