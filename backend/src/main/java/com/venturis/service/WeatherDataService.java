package com.venturis.service;

import com.venturis.model.ImpactLevel;
import com.venturis.model.WeatherData;
import com.venturis.repository.WeatherDataRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * Weather Data Service
 *
 * Business logic for managing weather data
 *
 * @author Venturis Team
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class WeatherDataService {

    private final WeatherDataRepository weatherDataRepository;

    /**
     * Get all weather data
     *
     * @return List of weather data
     */
    public List<WeatherData> getAllWeatherData() {
        log.debug("Getting all weather data");
        return weatherDataRepository.findAllOrderedByImpact();
    }

    /**
     * Get weather data by zone ID
     *
     * @param zoneId Zone identifier
     * @return WeatherData
     * @throws RuntimeException if not found
     */
    public WeatherData getWeatherByZone(String zoneId) {
        log.debug("Getting weather data for zone: {}", zoneId);
        return weatherDataRepository.findByZoneId(zoneId)
                .orElseThrow(() -> new RuntimeException("Weather data not found for zone: " + zoneId));
    }

    /**
     * Get high impact weather alerts
     *
     * @return List of high impact weather data
     */
    public List<WeatherData> getHighImpactWeather() {
        log.debug("Getting high impact weather data");
        return weatherDataRepository.findHighImpactWeather();
    }

    /**
     * Get weather data affecting a specific future
     *
     * @param futureId Future ID
     * @return List of weather data
     */
    public List<WeatherData> getWeatherByFuture(String futureId) {
        log.debug("Getting weather data affecting future: {}", futureId);
        return weatherDataRepository.findByAffectedFuture(futureId);
    }

    /**
     * Get recent weather data
     *
     * @param hoursAgo Number of hours to look back
     * @return List of weather data
     */
    public List<WeatherData> getRecentWeather(int hoursAgo) {
        Instant cutoff = Instant.now().minusSeconds(hoursAgo * 3600L);
        log.debug("Getting weather data since: {}", cutoff);
        return weatherDataRepository.findByTimestampAfter(cutoff);
    }

    /**
     * Save weather data
     *
     * @param weatherData Weather data to save
     * @return Saved weather data
     */
    @Transactional
    public WeatherData saveWeatherData(WeatherData weatherData) {
        log.info("Saving weather data for zone: {}", weatherData.getZoneId());
        return weatherDataRepository.save(weatherData);
    }

    /**
     * Delete weather data
     *
     * @param id Weather data ID
     */
    @Transactional
    public void deleteWeatherData(String id) {
        log.info("Deleting weather data with ID: {}", id);
        weatherDataRepository.deleteById(id);
    }
}
