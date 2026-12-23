package com.theeverafter.repository;

import com.theeverafter.model.DesignIdea;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository for DesignIdea entities. No custom queries yet - just the standard CRUD Spring gives for free.
public interface DesignIdeaRepository extends JpaRepository<DesignIdea, Long> {
}
