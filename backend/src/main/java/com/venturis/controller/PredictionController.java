package com.venturis.controller;

import com.venturis.dto.ApiResponse;
import com.venturis.model.Prediction;
import com.venturis.service.PredictionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Prediction Controller
 *
 * REST API endpoints for ML predictions
 *
 * @author Venturis Team
 */
@RestController
@RequestMapping("/api/predictions")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Predictions", description = "ML prediction endpoints")
public class PredictionController {

    private final PredictionService predictionService;

    /**
     * Get all latest predictions
     *
     * GET /api/predictions
     */
    @GetMapping
    @Operation(summary = "Get all predictions", description = "Retrieve latest predictions for all futures")
    public ResponseEntity<ApiResponse<List<Prediction>>> getAllPredictions() {
        log.info("GET /api/predictions");
        List<Prediction> predictions = predictionService.getLatestPredictions();
        return ResponseEntity.ok(ApiResponse.success(predictions));
    }

    /**
     * Get prediction by ID
     *
     * GET /api/predictions/{id}
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get prediction by ID", description = "Retrieve a specific prediction")
    public ResponseEntity<ApiResponse<Prediction>> getPredictionById(
            @Parameter(description = "Prediction ID") @PathVariable String id
    ) {
        log.info("GET /api/predictions/{}", id);
        Prediction prediction = predictionService.getPredictionById(id);
        return ResponseEntity.ok(ApiResponse.success(prediction));
    }

    /**
     * Get predictions for a specific future
     *
     * GET /api/predictions/future/{futureId}
     */
    @GetMapping("/future/{futureId}")
    @Operation(summary = "Get predictions by future", description = "Retrieve all predictions for a specific future")
    public ResponseEntity<ApiResponse<List<Prediction>>> getPredictionsByFuture(
            @Parameter(description = "Future ID") @PathVariable String futureId
    ) {
        log.info("GET /api/predictions/future/{}", futureId);
        List<Prediction> predictions = predictionService.getPredictionsByFuture(futureId);
        return ResponseEntity.ok(ApiResponse.success(predictions));
    }

    /**
     * Get latest prediction for a specific future
     *
     * GET /api/predictions/{futureId}/latest
     */
    @GetMapping("/{futureId}/latest")
    @Operation(summary = "Get latest prediction", description = "Retrieve the most recent prediction for a specific future")
    public ResponseEntity<ApiResponse<Prediction>> getLatestPrediction(
            @Parameter(description = "Future ID") @PathVariable String futureId
    ) {
        log.info("GET /api/predictions/{}/latest", futureId);
        Prediction prediction = predictionService.getLatestPredictionForFuture(futureId);
        return ResponseEntity.ok(ApiResponse.success(prediction));
    }

    /**
     * Get high confidence predictions
     *
     * GET /api/predictions/high-confidence?minConfidence=80
     */
    @GetMapping("/high-confidence")
    @Operation(summary = "Get high confidence predictions", description = "Retrieve predictions with high confidence levels")
    public ResponseEntity<ApiResponse<List<Prediction>>> getHighConfidencePredictions(
            @Parameter(description = "Minimum confidence level") @RequestParam(defaultValue = "80") int minConfidence
    ) {
        log.info("GET /api/predictions/high-confidence - minConfidence: {}", minConfidence);
        List<Prediction> predictions = predictionService.getHighConfidencePredictions(minConfidence);
        return ResponseEntity.ok(ApiResponse.success(predictions));
    }

    /**
     * Create or update prediction
     *
     * POST /api/predictions
     */
    @PostMapping
    @Operation(summary = "Create or update prediction", description = "Save a prediction")
    public ResponseEntity<ApiResponse<Prediction>> createOrUpdatePrediction(
            @RequestBody Prediction prediction
    ) {
        log.info("POST /api/predictions - futureId: {}", prediction.getFutureId());
        Prediction saved = predictionService.savePrediction(prediction);
        return ResponseEntity.ok(ApiResponse.success(saved, "Prediction saved successfully"));
    }
}
