package com.therootcause.fasaltrack.server.controller;

import com.therootcause.fasaltrack.server.entity.Farm;
import com.therootcause.fasaltrack.server.service.FarmService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;


/**
 * REST controller for managing farm-related operations.
 * Exposes endpoints for creating, retrieving, updating, and deleting farms.
 */
@RestController
@RequestMapping("/api/farms") // Base path for all endpoints in this controller
@RequiredArgsConstructor
public class FarmController {

    private final FarmService farmService;

    /**
     * Handles the HTTP POST request to create a new farm.
     *
     * @param farm The farm data from the request body. Must be valid.
     * @return A ResponseEntity with the created farm and HTTP status 201 (Created).
     */
    @PostMapping
    public ResponseEntity<Farm> createFarm(@Valid @RequestBody Farm farm) throws AccessDeniedException {
        Farm savedFarm = farmService.createFarm(farm);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedFarm);
    }

    /**
     * Handles the HTTP GET request to retrieve a single farm by its ID.
     *
     * @param id The ID of the farm, passed as a path variable.
     * @return A ResponseEntity with the found farm and HTTP status 200 (OK).
     */
    @GetMapping("/{id}")
    public ResponseEntity<Farm> getFarmById(@PathVariable Long id) {
        Farm farm = farmService.getFarmById(id);
        return ResponseEntity.ok(farm);
    }

    /**
     * Handles the HTTP GET request to retrieve all farms.
     *
     * @return A ResponseEntity with a list of all farms and HTTP status 200 (OK).
     */
    @GetMapping
    public ResponseEntity<List<Farm>> getAllFarms() {
        List<Farm> farms = farmService.getAllFarms();
        return ResponseEntity.ok(farms);
    }

    /**
     * Handles the HTTP GET request to retrieve all farms for a specific farmer.
     *
     * @param farmerId The ID of the farmer, passed as a path variable.
     * @return A ResponseEntity with a list of the farmer's farms and HTTP status 200 (OK).
     */
    @GetMapping("/farmer/{farmerId}")
    public ResponseEntity<List<Farm>> getFarmsByFarmer(@PathVariable Long farmerId) {
        List<Farm> farms = farmService.getFarmsByFarmerId(farmerId);
        return ResponseEntity.ok(farms);
    }

    /**
     * Handles the HTTP PUT request to update an existing farm.
     *
     * @param id The ID of the farm to update.
     * @param farmDetails The new farm data from the request body.
     * @return A ResponseEntity with the updated farm and HTTP status 200 (OK).
     */
    @PutMapping("/{id}")
    public ResponseEntity<Farm> updateFarm(@PathVariable Long id, @Valid @RequestBody Farm farmDetails) {
        Farm updatedFarm = farmService.updateFarm(id, farmDetails);
        return ResponseEntity.ok(updatedFarm);
    }

    /**
     * Handles the HTTP DELETE request to delete a farm.
     *
     * @param id The ID of the farm to delete.
     * @return A ResponseEntity with no content and HTTP status 204 (No Content).
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFarm(@PathVariable Long id) {
        farmService.deleteFarm(id);
        return ResponseEntity.noContent().build();
    }
}