package com.theeverafter.repository;

import com.theeverafter.model.WeddingEvent;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository for WeddingEvent entities. No custom queries yet - just the standard CRUD Spring gives for free.
public interface WeddingEventRepository extends JpaRepository<WeddingEvent, Long> {
}
