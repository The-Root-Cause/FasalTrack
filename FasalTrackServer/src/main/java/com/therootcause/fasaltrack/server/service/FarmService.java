package com.therootcause.fasaltrack.server.service;

import com.therootcause.fasaltrack.server.entity.Farm;

import java.nio.file.AccessDeniedException;
import java.util.List;

/**
 * Service interface defining business operations for managing farms.
 * This contract separates the business logic from the web (controller) layer.
 */
public interface FarmService {

    /**
     * Creates and saves a new farm.
     */
    Farm createFarm(Farm farm) throws AccessDeniedException;

    /**
     * Retrieves a farm by its unique ID.
     */
    Farm getFarmById(Long id);

    /**
     * Retrieves a list of all farms in the system.
     * @return A list of all farm entities.
     */
    List<Farm> getAllFarms();

    /**
     * Retrieves all farms associated with a specific farmer's ID.
     *
     * @param farmerId The ID of the farmer.
     * @return A list of farms belonging to the specified farmer.
     */
    List<Farm> getFarmsByFarmerId(Long farmerId);

    /**
     * Updates an existing farm's details.
     *
     * @param id The ID of the farm to update.
     * @param farmDetails A farm object containing the new details.
     * @return The updated farm entity.
     */
    Farm updateFarm(Long id, Farm farmDetails);

    /**
     * Deletes a farm by its ID.
     *
     * @param id The ID of the farm to delete.
     */
    void deleteFarm(Long id);
}