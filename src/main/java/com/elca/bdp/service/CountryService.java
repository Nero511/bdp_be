package com.elca.bdp.service;

import com.elca.bdp.dto.CountryDto;
import com.elca.bdp.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CountryService {

    private final CountryRepository countryRepository;

    public List<CountryDto> getAllCountries() {
        return countryRepository.findAll().stream()
                .map(country -> new CountryDto(
                        country.getId(),
                        country.getCode(),
                        country.getName()))
                .collect(Collectors.toList());
    }
}
