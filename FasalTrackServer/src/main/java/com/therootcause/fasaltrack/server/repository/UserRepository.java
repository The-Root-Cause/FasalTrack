package com.therootcause.fasaltrack.server.repository;

import com.therootcause.fasaltrack.server.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for User entity.
 * Provides basic CRUD and custom finder methods.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByPhoneNo(String phoneNo);

    Optional<User> findByAadhaarNo(String aadhaarNo);
}
