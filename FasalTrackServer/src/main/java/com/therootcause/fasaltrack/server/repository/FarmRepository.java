package com.therootcause.fasaltrack.server.repository;

import com.therootcause.fasaltrack.server.entity.Farm;
import com.therootcause.fasaltrack.server.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Spring Data JPA repository for the {@link Farm} entity.
 * Provides standard CRUD (Create, Read, Update, Delete) operations and custom finder methods.
 */
public interface FarmRepository extends JpaRepository<Farm, Long> {

    /**
     * Finds all farms owned by a specific farmer.
     * This method is automatically implemented by Spring Data JPA based on its name.
     *
     * @param farmer The User entity representing the farmer.
     * @return A list of farms belonging to the specified farmer.
     */
    List<Farm> findByFarmer(User farmer);

}