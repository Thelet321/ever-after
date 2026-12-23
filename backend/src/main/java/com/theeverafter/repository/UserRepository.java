package com.theeverafter.repository;

import com.theeverafter.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository for User entities. No custom queries yet - just the standard CRUD Spring gives for free.
public interface UserRepository extends JpaRepository<User, Long> {
}
