package com.venturis.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Prediction Entity
 *
 * Represents an ML-generated prediction for a futures contract
 *
 * @author Venturis Team
 */
@Entity
@Table(name = "predictions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Prediction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    /**
     * ID of the related future
     */
    @Column(nullable = false)
    private String futureId;

    /**
     * Name of the future (denormalized for convenience)
     */
    @Column(nullable = false)
    private String futureName;

    /**
     * Date when prediction was made
     */
    @Column(nullable = false)
    private LocalDate predictionDate;

    /**
     * Target date for the prediction
     */
    @Column(nullable = false)
    private LocalDate targetDate;

    /**
     * Predicted low price
     */
    @Column(nullable = false)
    private Double predictedLow;

    /**
     * Predicted mid price
     */
    @Column(nullable = false)
    private Double predictedMid;

    /**
     * Predicted high price
     */
    @Column(nullable = false)
    private Double predictedHigh;

    /**
     * Prediction confidence (0-100)
     */
    @Column(nullable = false)
    private Integer confidence;

    /**
     * Predicted trend direction
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TrendDirection trend;

    /**
     * Factors contributing to the prediction
     */
    @ElementCollection
    @CollectionTable(name = "prediction_factors", joinColumns = @JoinColumn(name = "prediction_id"))
    @Builder.Default
    private List<PredictionFactor> factors = new ArrayList<>();

    /**
     * Historical accuracy of this prediction (optional)
     */
    private Double accuracy;

    /**
     * Model version used for prediction
     */
    @Column(nullable = false)
    private String modelVersion;

    /**
     * Creation timestamp
     */
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }
}
