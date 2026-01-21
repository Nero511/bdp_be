package com.elca.bdp.service;

import com.elca.bdp.dto.PlaceDto;
import com.elca.bdp.exception.ResourceNotFoundException;
import com.elca.bdp.repository.CountryRepository;
import com.elca.bdp.repository.PlaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PlaceService {

    private final PlaceRepository placeRepository;
    private final CountryRepository countryRepository;

    public List<PlaceDto> getPlacesByCountryId(UUID countryId) {
        // Validate that country exists
        if (!countryRepository.existsById(countryId)) {
            throw new ResourceNotFoundException("Country", "id", countryId);
        }

        return placeRepository.findByCountryId(countryId).stream()
                .map(place -> new PlaceDto(
                        place.getId(),
                        place.getName(),
                        place.getCountry().getId()))
                .collect(Collectors.toList());
    }
}
