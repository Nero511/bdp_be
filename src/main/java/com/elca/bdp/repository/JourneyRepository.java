package com.elca.bdp.repository;

import com.elca.bdp.entity.Journey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface JourneyRepository extends JpaRepository<Journey, UUID> {

    List<Journey> findByCountryId(UUID countryId);
}
