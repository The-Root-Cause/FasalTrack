package com.therootcause.fasaltrack.server.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Represents a physical farm belonging to a Farmer (User).
 * This entity holds details about a farm's location, size, and its owner.
 */
@Entity
@Table(name = "farms")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Farm {

    /**
     * The unique identifier for the farm.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "farm_id")
    private Long farmId;

    /**
     * The user (farmer) who owns this farm. This establishes a many-to-one relationship,
     * as many farms can belong to one farmer. It is a mandatory field.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "farmer_id", nullable = false)
    @NotNull
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private User farmer;

    /**
     * The full physical address or a descriptive location of the farm.
     */
    @NotBlank
    @Column(name = "address", nullable = false, columnDefinition = "TEXT")
    private String address;

    /**
     * The name of the village where the farm is located.
     */
    @Size(max = 50, message = "Village name cannot exceed 50 characters")
    @Column(length = 50)
    private String village;

    /**
     * The name of the district where the farm is located.
     */
    @Size(max = 50, message = "District name cannot exceed 50 characters")
    @Column(length = 50)
    private String district;

    /**
     * The name of the state where the farm is located.
     */
    @Size(max = 50, message = "State name cannot exceed 50 characters")
    @Column(length = 50)
    private String state;

    /**
     * The total area of the farm, measured in acres.
     * The value must be positive and is stored with a precision of 5 digits, 2 of which are decimal places.
     */
    @NotNull
    @DecimalMin(value = "0.01", message = "Area must be greater than 0")
    @Digits(integer = 3, fraction = 2)
    @Column(name = "area_acres", nullable = false, precision = 5, scale = 2)
    private BigDecimal areaAcres;
}