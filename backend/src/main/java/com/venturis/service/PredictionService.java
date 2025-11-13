package com.venturis.service;

import com.venturis.model.Prediction;
import com.venturis.repository.PredictionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * Prediction Service
 *
 * Business logic for managing ML predictions
 *
 * @author Venturis Team
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class PredictionService {

    private final PredictionRepository predictionRepository;

    /**
     * Get all predictions
     *
     * @return List of all predictions
     */
    public List<Prediction> getAllPredictions() {
        log.debug("Getting all predictions");
        return predictionRepository.findAll();
    }

    /**
     * Get latest predictions for all futures
     *
     * @return List of latest predictions
     */
    public List<Prediction> getLatestPredictions() {
        log.debug("Getting latest predictions for all futures");
        return predictionRepository.findLatestPredictionsForAllFutures();
    }

    /**
     * Get prediction by ID
     *
     * @param id Prediction ID
     * @return Prediction
     * @throws RuntimeException if not found
     */
    public Prediction getPredictionById(String id) {
        log.debug("Getting prediction by ID: {}", id);
        return predictionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prediction not found with id: " + id));
    }

    /**
     * Get predictions for a specific future
     *
     * @param futureId Future ID
     * @return List of predictions
     */
    public List<Prediction> getPredictionsByFuture(String futureId) {
        log.debug("Getting predictions for future: {}", futureId);
        return predictionRepository.findByFutureIdOrderByPredictionDateDesc(futureId);
    }

    /**
     * Get latest prediction for a specific future
     *
     * @param futureId Future ID
     * @return Latest prediction
     * @throws RuntimeException if not found
     */
    public Prediction getLatestPredictionForFuture(String futureId) {
        log.debug("Getting latest prediction for future: {}", futureId);
        return predictionRepository.findFirstByFutureIdOrderByPredictionDateDesc(futureId)
                .orElseThrow(() -> new RuntimeException("No prediction found for future: " + futureId));
    }

    /**
     * Get high confidence predictions
     *
     * @param minConfidence Minimum confidence level
     * @return List of predictions
     */
    public List<Prediction> getHighConfidencePredictions(int minConfidence) {
        log.debug("Getting predictions with confidence >= {}", minConfidence);
        return predictionRepository.findHighConfidencePredictions(minConfidence);
    }

    /**
     * Get predictions by target date
     *
     * @param targetDate Target date
     * @return List of predictions
     */
    public List<Prediction> getPredictionsByTargetDate(LocalDate targetDate) {
        log.debug("Getting predictions for target date: {}", targetDate);
        return predictionRepository.findByTargetDate(targetDate);
    }

    /**
     * Save prediction
     *
     * @param prediction Prediction to save
     * @return Saved prediction
     */
    @Transactional
    public Prediction savePrediction(Prediction prediction) {
        log.info("Saving prediction for future: {}", prediction.getFutureId());
        return predictionRepository.save(prediction);
    }

    /**
     * Delete prediction
     *
     * @param id Prediction ID
     */
    @Transactional
    public void deletePrediction(String id) {
        log.info("Deleting prediction with ID: {}", id);
        predictionRepository.deleteById(id);
    }

    /**
     * Get count of predictions for a future
     *
     * @param futureId Future ID
     * @return Count
     */
    public long getCountByFuture(String futureId) {
        return predictionRepository.countByFutureId(futureId);
    }
}
