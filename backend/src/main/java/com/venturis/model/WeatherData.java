package com.venturis.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Weather Data Entity
 *
 * Represents weather information for a production zone that may affect futures prices
 *
 * @author Venturis Team
 */
@Entity
@Table(name = "weather_data")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    /**
     * Production zone identifier
     */
    @Column(nullable = false)
    private String zoneId;

    /**
     * Zone display name
     */
    @Column(nullable = false)
    private String zoneName;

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
     * Current weather condition
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WeatherCondition condition;

    /**
     * Temperature in Celsius
     */
    @Column(nullable = false)
    private Double temperature;

    /**
     * Humidity percentage
     */
    @Column(nullable = false)
    private Double humidity;

    /**
     * Precipitation in mm
     */
    @Column(nullable = false)
    private Double precipitation;

    /**
     * Wind speed in km/h
     */
    @Column(nullable = false)
    private Double windSpeed;

    /**
     * Impact level on production
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ImpactLevel impactLevel;

    /**
     * IDs of affected futures
     */
    @ElementCollection
    @CollectionTable(name = "weather_affected_futures", joinColumns = @JoinColumn(name = "weather_id"))
    @Column(name = "future_id")
    @Builder.Default
    private List<String> affectedFutures = new ArrayList<>();

    /**
     * Data timestamp
     */
    @Column(nullable = false)
    private Instant timestamp;

    /**
     * Creation timestamp
     */
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        if (timestamp == null) {
            timestamp = Instant.now();
        }
    }
}
