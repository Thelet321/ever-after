package com.theeverafter.repository;

import com.theeverafter.model.WeddingTable;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository for WeddingTable entities. No custom queries yet - just the standard CRUD Spring gives for free.
public interface WeddingTableRepository extends JpaRepository<WeddingTable, Long> {
}
