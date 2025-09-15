package com.therootcause.fasaltrack.server.service;

import com.therootcause.fasaltrack.server.entity.Farm;
import com.therootcause.fasaltrack.server.entity.User;
import com.therootcause.fasaltrack.server.repository.FarmRepository;
import com.therootcause.fasaltrack.server.repository.UserRepository;
import com.therootcause.fasaltrack.server.service.FarmService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.file.AccessDeniedException;
import java.util.List;


/**
 * Implementation of the {@link FarmService} interface.
 * This class contains the business logic for farm management and interacts with the data layer.
 */
@Service
@RequiredArgsConstructor
@Transactional
public class FarmServiceImpl implements FarmService {

    private final FarmRepository farmRepository;
    private final UserRepository userRepository;


    @Override
    public Farm createFarm(Farm farm) throws AccessDeniedException{
        // Step 1: Verify the user (farmer) exists
        Long farmerId = farm.getFarmer().getId();
        User user = userRepository.findById(farmerId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + farmerId));

        // Step 2: 🔐 Check if the user's role is FARMER
        if (user.getRole() != User.Role.FARMER) {
            // If the user is not a farmer, throw an exception
            throw new AccessDeniedException("User with ID " + farmerId + " is not a FARMER and cannot create a farm.");
        }

        // Step 3: If the check passes, proceed with creating the farm
        farm.setFarmer(user);
        return farmRepository.save(farm);
    }

    @Override
    @Transactional(readOnly = true) // This is a read operation, so mark it as such for performance.
    public Farm getFarmById(Long id) {
        return farmRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Farm not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Farm> getAllFarms() {
        return farmRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Farm> getFarmsByFarmerId(Long farmerId) {
        // First, ensure the farmer exists.
        User farmer = userRepository.findById(farmerId)
                .orElseThrow(() -> new EntityNotFoundException("Farmer not found with id: " + farmerId));

        // Then, use the repository's custom finder method.
        return farmRepository.findByFarmer(farmer);
    }

    @Override
    public Farm updateFarm(Long id, Farm farmDetails) {
        // getFarmById ensures the farm exists before we try to update it.
        Farm existingFarm = getFarmById(id);

        // Update the properties of the existing farm with the new details.
        existingFarm.setAddress(farmDetails.getAddress());
        existingFarm.setVillage(farmDetails.getVillage());
        existingFarm.setDistrict(farmDetails.getDistrict());
        existingFarm.setState(farmDetails.getState());
        existingFarm.setAreaAcres(farmDetails.getAreaAcres());

        // For security and data integrity, we explicitly prevent changing the farm's owner here.
        return farmRepository.save(existingFarm);
    }

    @Override
    public void deleteFarm(Long id) {
        // Ensure the farm exists before attempting to delete it.
        Farm farm = getFarmById(id);
        farmRepository.delete(farm);
    }
}
