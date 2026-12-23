package com.theeverafter.repository;

import com.theeverafter.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository for Vendor entities. No custom queries yet - just the standard CRUD Spring gives for free.
public interface VendorRepository extends JpaRepository<Vendor, Long> {
}
