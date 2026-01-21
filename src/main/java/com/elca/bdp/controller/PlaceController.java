package com.elca.bdp.controller;

import com.elca.bdp.dto.PlaceDto;
import com.elca.bdp.service.PlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/places")
@RequiredArgsConstructor
public class PlaceController {

    private final PlaceService placeService;

    @GetMapping
    public ResponseEntity<List<PlaceDto>> getPlacesByCountry(
            @RequestParam UUID countryId) {
        return ResponseEntity.ok(placeService.getPlacesByCountryId(countryId));
    }
}
