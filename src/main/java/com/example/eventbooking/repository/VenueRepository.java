package com.example.eventbooking.repository;

import com.example.eventbooking.model.Venue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VenueRepository extends JpaRepository<Venue, String> {
    List<Venue> findByLocationContainingIgnoreCaseOrNameContainingIgnoreCase(String location, String name);
}
