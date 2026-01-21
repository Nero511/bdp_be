package com.elca.bdp.mapper;

import com.elca.bdp.dto.JourneyRequest;
import com.elca.bdp.dto.JourneyResponse;
import com.elca.bdp.entity.Country;
import com.elca.bdp.entity.Currency;
import com.elca.bdp.entity.Journey;
import org.springframework.stereotype.Component;

@Component
public class JourneyMapper {

    public JourneyResponse toResponse(Journey journey) {
        return new JourneyResponse(
                journey.getId(),
                journey.getName(),
                journey.getDescription(),
                journey.getCountry().getId(),
                journey.getPlaceId(),
                journey.getCurrency().getId(),
                journey.getFromDate(),
                journey.getToDate(),
                journey.getAmount(),
                journey.getDurationDay(),
                journey.getDurationNight(),
                journey.getStatus(),
                journey.getImageUrl(),
                journey.getCreatedAt(),
                journey.getUpdatedAt());
    }

    public Journey toEntity(JourneyRequest request, Country country, Currency currency) {
        Journey journey = new Journey();
        journey.setName(request.name());
        journey.setDescription(request.description());
        journey.setCountry(country);
        journey.setPlaceId(request.placeId());
        journey.setCurrency(currency);
        journey.setFromDate(request.fromDate());
        journey.setToDate(request.toDate());
        journey.setAmount(request.amount());
        journey.setDurationDay(request.durationDay());
        journey.setDurationNight(request.durationNight());
        journey.setStatus(request.status());
        journey.setImageUrl(request.imageUrl());
        return journey;
    }

    public void updateEntity(Journey journey, JourneyRequest request, Country country, Currency currency) {
        journey.setName(request.name());
        journey.setDescription(request.description());
        journey.setCountry(country);
        journey.setPlaceId(request.placeId());
        journey.setCurrency(currency);
        journey.setFromDate(request.fromDate());
        journey.setToDate(request.toDate());
        journey.setAmount(request.amount());
        journey.setDurationDay(request.durationDay());
        journey.setDurationNight(request.durationNight());
        journey.setStatus(request.status());
        journey.setImageUrl(request.imageUrl());
    }
}
