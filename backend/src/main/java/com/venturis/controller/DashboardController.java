package com.venturis.controller;

import com.venturis.dto.ApiResponse;
import com.venturis.model.FutureIndex;
import com.venturis.model.NewsItem;
import com.venturis.model.WeatherData;
import com.venturis.service.FutureIndexService;
import com.venturis.service.NewsItemService;
import com.venturis.service.WeatherDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Dashboard Controller
 *
 * REST API endpoints for dashboard statistics
 *
 * @author Venturis Team
 */
@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Dashboard", description = "Dashboard and statistics endpoints")
public class DashboardController {

    private final FutureIndexService futureIndexService;
    private final NewsItemService newsItemService;
    private final WeatherDataService weatherDataService;

    /**
     * Dashboard statistics DTO
     */
    @Data
    @Builder
    @AllArgsConstructor
    public static class DashboardStats {
        private Long totalFutures;
        private List<FutureIndex> topGainers;
        private List<FutureIndex> topLosers;
        private List<FutureIndex> mostVolatile;
        private List<NewsItem> highImpactNews;
        private List<WeatherData> criticalWeatherAlerts;
    }

    /**
     * Get dashboard statistics
     *
     * GET /api/dashboard/stats
     */
    @GetMapping("/stats")
    @Operation(summary = "Get dashboard stats", description = "Retrieve aggregated statistics for the dashboard")
    public ResponseEntity<ApiResponse<DashboardStats>> getDashboardStats() {
        log.info("GET /api/dashboard/stats");

        DashboardStats stats = DashboardStats.builder()
                .totalFutures(futureIndexService.getTotalCount())
                .topGainers(futureIndexService.getTopGainers(5))
                .topLosers(futureIndexService.getTopLosers(5))
                .mostVolatile(futureIndexService.getMostVolatile(5))
                .highImpactNews(newsItemService.getHighImpactNews(70, 10))
                .criticalWeatherAlerts(weatherDataService.getHighImpactWeather())
                .build();

        return ResponseEntity.ok(ApiResponse.success(stats));
    }
}
