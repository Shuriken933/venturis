package com.venturis.repository;

import com.venturis.model.Prediction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Prediction Repository
 *
 * Data access layer for Prediction entities
 *
 * @author Venturis Team
 */
@Repository
public interface PredictionRepository extends JpaRepository<Prediction, String> {

    /**
     * Find predictions for a specific future
     */
    List<Prediction> findByFutureIdOrderByPredictionDateDesc(String futureId);

    /**
     * Find the most recent prediction for a specific future
     */
    Optional<Prediction> findFirstByFutureIdOrderByPredictionDateDesc(String futureId);

    /**
     * Find predictions by target date
     */
    List<Prediction> findByTargetDate(LocalDate targetDate);

    /**
     * Find predictions made on a specific date
     */
    List<Prediction> findByPredictionDate(LocalDate predictionDate);

    /**
     * Find predictions with confidence above threshold
     */
    @Query("SELECT p FROM Prediction p WHERE p.confidence >= :minConfidence ORDER BY p.confidence DESC")
    List<Prediction> findHighConfidencePredictions(Integer minConfidence);

    /**
     * Find latest predictions for all futures
     */
    @Query("SELECT p FROM Prediction p WHERE p.createdAt = " +
           "(SELECT MAX(p2.createdAt) FROM Prediction p2 WHERE p2.futureId = p.futureId)")
    List<Prediction> findLatestPredictionsForAllFutures();

    /**
     * Find predictions by model version
     */
    List<Prediction> findByModelVersion(String modelVersion);

    /**
     * Count predictions for a specific future
     */
    long countByFutureId(String futureId);
}
