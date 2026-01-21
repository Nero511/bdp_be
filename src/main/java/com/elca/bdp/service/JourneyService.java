package com.elca.bdp.service;

import com.elca.bdp.dto.JourneyRequest;
import com.elca.bdp.dto.JourneyResponse;
import com.elca.bdp.entity.Country;
import com.elca.bdp.entity.Currency;
import com.elca.bdp.entity.Journey;
import com.elca.bdp.exception.ResourceNotFoundException;
import com.elca.bdp.mapper.JourneyMapper;
import com.elca.bdp.repository.CountryRepository;
import com.elca.bdp.repository.CurrencyRepository;
import com.elca.bdp.repository.JourneyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class JourneyService {

    private final JourneyRepository journeyRepository;
    private final CountryRepository countryRepository;
    private final CurrencyRepository currencyRepository;
    private final JourneyMapper journeyMapper;

    @Transactional
    public JourneyResponse createJourney(JourneyRequest request) {
        // Validate country exists
        Country country = countryRepository.findById(request.countryId())
                .orElseThrow(() -> new ResourceNotFoundException("Country", "id", request.countryId()));

        // Validate currency exists
        Currency currency = currencyRepository.findById(request.currencyId())
                .orElseThrow(() -> new ResourceNotFoundException("Currency", "id", request.currencyId()));

        // Note: placeId is NOT validated - it's stored as UUID without FK constraint
        Journey journey = journeyMapper.toEntity(request, country, currency);
        Journey savedJourney = journeyRepository.save(journey);

        return journeyMapper.toResponse(savedJourney);
    }

    public List<JourneyResponse> getAllJourneys() {
        return journeyRepository.findAll().stream()
                .map(journeyMapper::toResponse)
                .collect(Collectors.toList());
    }

    public JourneyResponse getJourneyById(UUID id) {
        Journey journey = journeyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Journey", "id", id));
        return journeyMapper.toResponse(journey);
    }

    public List<JourneyResponse> getJourneysByCountryId(UUID countryId) {
        // Validate that country exists
        if (!countryRepository.existsById(countryId)) {
            throw new ResourceNotFoundException("Country", "id", countryId);
        }

        return journeyRepository.findByCountryId(countryId).stream()
                .map(journeyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public JourneyResponse updateJourney(UUID id, JourneyRequest request) {
        // Validate journey exists
        Journey journey = journeyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Journey", "id", id));

        // Validate country exists
        Country country = countryRepository.findById(request.countryId())
                .orElseThrow(() -> new ResourceNotFoundException("Country", "id", request.countryId()));

        // Validate currency exists
        Currency currency = currencyRepository.findById(request.currencyId())
                .orElseThrow(() -> new ResourceNotFoundException("Currency", "id", request.currencyId()));

        // Update entity
        journeyMapper.updateEntity(journey, request, country, currency);
        Journey updatedJourney = journeyRepository.save(journey);

        return journeyMapper.toResponse(updatedJourney);
    }

    @Transactional
    public void deleteJourney(UUID id) {
        if (!journeyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Journey", "id", id);
        }
        journeyRepository.deleteById(id);
    }
}
