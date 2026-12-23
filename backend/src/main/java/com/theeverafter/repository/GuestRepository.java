package com.theeverafter.repository;

import com.theeverafter.model.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository for Guest entities. No custom queries yet - just the standard CRUD Spring gives for free.
public interface GuestRepository extends JpaRepository<Guest, Long> {
}
