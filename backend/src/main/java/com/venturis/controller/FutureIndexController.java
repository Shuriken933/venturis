package com.venturis.controller;

import com.venturis.dto.ApiResponse;
import com.venturis.model.CommodityType;
import com.venturis.model.FutureIndex;
import com.venturis.model.Region;
import com.venturis.service.FutureIndexService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Future Index Controller
 *
 * REST API endpoints for futures market data
 *
 * @author Venturis Team
 */
@RestController
@RequestMapping("/api/futures")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Futures", description = "Futures market data endpoints")
public class FutureIndexController {

    private final FutureIndexService futureIndexService;

    /**
     * Get all futures with optional filters
     *
     * GET /api/futures?commodityType=ENERGY&region=NORTH_AMERICA&page=0&size=20
     */
    @GetMapping
    @Operation(summary = "Get all futures", description = "Retrieve all futures with optional filtering and pagination")
    public ResponseEntity<ApiResponse<Page<FutureIndex>>> getAllFutures(
            @Parameter(description = "Commodity type filter") @RequestParam(required = false) CommodityType commodityType,
            @Parameter(description = "Region filter") @RequestParam(required = false) Region region,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size
    ) {
        log.info("GET /api/futures - commodityType: {}, region: {}, page: {}, size: {}",
                 commodityType, region, page, size);

        Page<FutureIndex> futures = futureIndexService.getAllFutures(
                commodityType,
                region,
                PageRequest.of(page, size)
        );

        return ResponseEntity.ok(ApiResponse.success(futures));
    }

    /**
     * Get future by ID
     *
     * GET /api/futures/{id}
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get future by ID", description = "Retrieve detailed information for a specific future")
    public ResponseEntity<ApiResponse<FutureIndex>> getFutureById(
            @Parameter(description = "Future ID") @PathVariable String id
    ) {
        log.info("GET /api/futures/{}", id);
        FutureIndex future = futureIndexService.getFutureById(id);
        return ResponseEntity.ok(ApiResponse.success(future));
    }

    /**
     * Get future by symbol
     *
     * GET /api/futures/symbol/{symbol}
     */
    @GetMapping("/symbol/{symbol}")
    @Operation(summary = "Get future by symbol", description = "Retrieve future by trading symbol")
    public ResponseEntity<ApiResponse<FutureIndex>> getFutureBySymbol(
            @Parameter(description = "Trading symbol") @PathVariable String symbol
    ) {
        log.info("GET /api/futures/symbol/{}", symbol);
        FutureIndex future = futureIndexService.getFutureBySymbol(symbol);
        return ResponseEntity.ok(ApiResponse.success(future));
    }

    /**
     * Get top gainers
     *
     * GET /api/futures/top-gainers?limit=5
     */
    @GetMapping("/top-gainers")
    @Operation(summary = "Get top gainers", description = "Retrieve futures with highest positive price changes")
    public ResponseEntity<ApiResponse<List<FutureIndex>>> getTopGainers(
            @Parameter(description = "Number of results") @RequestParam(defaultValue = "5") int limit
    ) {
        log.info("GET /api/futures/top-gainers - limit: {}", limit);
        List<FutureIndex> futures = futureIndexService.getTopGainers(limit);
        return ResponseEntity.ok(ApiResponse.success(futures));
    }

    /**
     * Get top losers
     *
     * GET /api/futures/top-losers?limit=5
     */
    @GetMapping("/top-losers")
    @Operation(summary = "Get top losers", description = "Retrieve futures with highest negative price changes")
    public ResponseEntity<ApiResponse<List<FutureIndex>>> getTopLosers(
            @Parameter(description = "Number of results") @RequestParam(defaultValue = "5") int limit
    ) {
        log.info("GET /api/futures/top-losers - limit: {}", limit);
        List<FutureIndex> futures = futureIndexService.getTopLosers(limit);
        return ResponseEntity.ok(ApiResponse.success(futures));
    }

    /**
     * Get most volatile futures
     *
     * GET /api/futures/most-volatile?limit=5
     */
    @GetMapping("/most-volatile")
    @Operation(summary = "Get most volatile", description = "Retrieve futures with highest volatility index")
    public ResponseEntity<ApiResponse<List<FutureIndex>>> getMostVolatile(
            @Parameter(description = "Number of results") @RequestParam(defaultValue = "5") int limit
    ) {
        log.info("GET /api/futures/most-volatile - limit: {}", limit);
        List<FutureIndex> futures = futureIndexService.getMostVolatile(limit);
        return ResponseEntity.ok(ApiResponse.success(futures));
    }

    /**
     * Get chart data for a future (placeholder - would integrate with time-series data)
     *
     * GET /api/futures/{id}/chart?timeframe=1M
     */
    @GetMapping("/{id}/chart")
    @Operation(summary = "Get chart data", description = "Retrieve historical price chart data for a future")
    public ResponseEntity<ApiResponse<String>> getChartData(
            @Parameter(description = "Future ID") @PathVariable String id,
            @Parameter(description = "Timeframe (1D, 1W, 1M, 3M, 1Y, ALL)") @RequestParam(defaultValue = "1M") String timeframe
    ) {
        log.info("GET /api/futures/{}/chart - timeframe: {}", id, timeframe);
        // TODO: Implement chart data retrieval from time-series database
        return ResponseEntity.ok(ApiResponse.success("Chart data endpoint - implementation pending"));
    }

    /**
     * Create or update future
     *
     * POST /api/futures
     */
    @PostMapping
    @Operation(summary = "Create or update future", description = "Create a new future or update an existing one")
    public ResponseEntity<ApiResponse<FutureIndex>> createOrUpdateFuture(
            @RequestBody FutureIndex futureIndex
    ) {
        log.info("POST /api/futures - symbol: {}", futureIndex.getSymbol());
        FutureIndex saved = futureIndexService.saveFuture(futureIndex);
        return ResponseEntity.ok(ApiResponse.success(saved, "Future saved successfully"));
    }

    /**
     * Delete future
     *
     * DELETE /api/futures/{id}
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete future", description = "Delete a future by ID")
    public ResponseEntity<ApiResponse<Void>> deleteFuture(
            @Parameter(description = "Future ID") @PathVariable String id
    ) {
        log.info("DELETE /api/futures/{}", id);
        futureIndexService.deleteFuture(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Future deleted successfully"));
    }
}
