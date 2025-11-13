package com.venturis.controller;

import com.venturis.dto.ApiResponse;
import com.venturis.model.WeatherData;
import com.venturis.service.WeatherDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Weather Data Controller
 *
 * REST API endpoints for weather data
 *
 * @author Venturis Team
 */
@RestController
@RequestMapping("/api/weather")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Weather", description = "Weather data endpoints")
public class WeatherDataController {

    private final WeatherDataService weatherDataService;

    /**
     * Get all weather data
     *
     * GET /api/weather
     */
    @GetMapping
    @Operation(summary = "Get all weather data", description = "Retrieve weather data for all production zones")
    public ResponseEntity<ApiResponse<List<WeatherData>>> getAllWeatherData() {
        log.info("GET /api/weather");
        List<WeatherData> weatherData = weatherDataService.getAllWeatherData();
        return ResponseEntity.ok(ApiResponse.success(weatherData));
    }

    /**
     * Get weather data by zone
     *
     * GET /api/weather/zones/{zoneId}
     */
    @GetMapping("/zones/{zoneId}")
    @Operation(summary = "Get weather by zone", description = "Retrieve weather data for a specific production zone")
    public ResponseEntity<ApiResponse<WeatherData>> getWeatherByZone(
            @Parameter(description = "Zone ID") @PathVariable String zoneId
    ) {
        log.info("GET /api/weather/zones/{}", zoneId);
        WeatherData weatherData = weatherDataService.getWeatherByZone(zoneId);
        return ResponseEntity.ok(ApiResponse.success(weatherData));
    }

    /**
     * Get high impact weather alerts
     *
     * GET /api/weather/high-impact
     */
    @GetMapping("/high-impact")
    @Operation(summary = "Get high impact weather", description = "Retrieve weather data with high or critical impact levels")
    public ResponseEntity<ApiResponse<List<WeatherData>>> getHighImpactWeather() {
        log.info("GET /api/weather/high-impact");
        List<WeatherData> weatherData = weatherDataService.getHighImpactWeather();
        return ResponseEntity.ok(ApiResponse.success(weatherData));
    }

    /**
     * Get weather affecting a specific future
     *
     * GET /api/weather/future/{futureId}
     */
    @GetMapping("/future/{futureId}")
    @Operation(summary = "Get weather by future", description = "Retrieve weather data affecting a specific future")
    public ResponseEntity<ApiResponse<List<WeatherData>>> getWeatherByFuture(
            @Parameter(description = "Future ID") @PathVariable String futureId
    ) {
        log.info("GET /api/weather/future/{}", futureId);
        List<WeatherData> weatherData = weatherDataService.getWeatherByFuture(futureId);
        return ResponseEntity.ok(ApiResponse.success(weatherData));
    }

    /**
     * Create or update weather data
     *
     * POST /api/weather
     */
    @PostMapping
    @Operation(summary = "Create or update weather data", description = "Save weather data for a production zone")
    public ResponseEntity<ApiResponse<WeatherData>> createOrUpdateWeather(
            @RequestBody WeatherData weatherData
    ) {
        log.info("POST /api/weather - zone: {}", weatherData.getZoneId());
        WeatherData saved = weatherDataService.saveWeatherData(weatherData);
        return ResponseEntity.ok(ApiResponse.success(saved, "Weather data saved successfully"));
    }
}
