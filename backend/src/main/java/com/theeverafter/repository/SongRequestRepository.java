package com.theeverafter.repository;

import com.theeverafter.model.SongRequest;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository for SongRequest entities. No custom queries yet - just the standard CRUD Spring gives for free.
public interface SongRequestRepository extends JpaRepository<SongRequest, Long> {
}
