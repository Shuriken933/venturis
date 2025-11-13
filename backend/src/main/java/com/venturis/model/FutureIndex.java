package com.venturis.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Future Index Entity
 *
 * Represents a futures market contract with current pricing and prediction data
 *
 * @author Venturis Team
 */
@Entity
@Table(name = "future_indices")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FutureIndex {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    /**
     * Display name of the future
     */
    @Column(nullable = false)
    private String name;

    /**
     * Trading symbol
     */
    @Column(nullable = false, unique = true)
    private String symbol;

    /**
     * Type of commodity
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CommodityType commodityType;

    /**
     * Geographic region
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Region region;

    /**
     * Latitude coordinate
     */
    @Column(nullable = false)
    private Double latitude;

    /**
     * Longitude coordinate
     */
    @Column(nullable = false)
    private Double longitude;

    /**
     * Current market price
     */
    @Column(nullable = false)
    private Double currentPrice;

    /**
     * Previous closing price
     */
    @Column(nullable = false)
    private Double previousClose;

    /**
     * Percentage change from previous close
     */
    @Column(nullable = false)
    private Double changePercent;

    /**
     * Trading volume
     */
    @Column(nullable = false)
    private Long volume;

    /**
     * Open interest
     */
    @Column(nullable = false)
    private Long openInterest;

    /**
     * Predicted low price
     */
    private Double predictedLow;

    /**
     * Predicted mid price
     */
    private Double predictedMid;

    /**
     * Predicted high price
     */
    private Double predictedHigh;

    /**
     * Prediction confidence (0-100)
     */
    private Integer confidence;

    /**
     * Market trend direction
     */
    @Enumerated(EnumType.STRING)
    private TrendDirection trend;

    /**
     * Volatility index (0-100)
     */
    @Column(nullable = false)
    private Double volatilityIndex;

    /**
     * Optional description
     */
    @Column(length = 1000)
    private String description;

    /**
     * Last update timestamp
     */
    @Column(nullable = false)
    private Instant lastUpdated;

    /**
     * Creation timestamp
     */
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        lastUpdated = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        lastUpdated = Instant.now();
    }
}
