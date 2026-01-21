package com.elca.bdp.controller;

import com.elca.bdp.dto.JourneyRequest;
import com.elca.bdp.dto.JourneyResponse;
import com.elca.bdp.service.JourneyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/journeys")
@RequiredArgsConstructor
public class JourneyController {

    private final JourneyService journeyService;

    @PostMapping
    public ResponseEntity<JourneyResponse> createJourney(@Valid @RequestBody JourneyRequest request) {
        JourneyResponse response = journeyService.createJourney(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JourneyResponse>> getJourneys(
            @RequestParam(required = false) UUID countryId) {
        if (countryId != null) {
            return ResponseEntity.ok(journeyService.getJourneysByCountryId(countryId));
        }
        return ResponseEntity.ok(journeyService.getAllJourneys());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JourneyResponse> getJourneyById(@PathVariable UUID id) {
        return ResponseEntity.ok(journeyService.getJourneyById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JourneyResponse> updateJourney(
            @PathVariable UUID id,
            @Valid @RequestBody JourneyRequest request) {
        return ResponseEntity.ok(journeyService.updateJourney(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJourney(@PathVariable UUID id) {
        journeyService.deleteJourney(id);
        return ResponseEntity.noContent().build();
    }
}
