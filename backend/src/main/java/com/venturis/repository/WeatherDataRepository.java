package com.venturis.repository;

import com.venturis.model.ImpactLevel;
import com.venturis.model.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Weather Data Repository
 *
 * Data access layer for WeatherData entities
 *
 * @author Venturis Team
 */
@Repository
public interface WeatherDataRepository extends JpaRepository<WeatherData, String> {

    /**
     * Find weather data by zone ID
     */
    Optional<WeatherData> findByZoneId(String zoneId);

    /**
     * Find all weather data ordered by impact level
     */
    @Query("SELECT w FROM WeatherData w ORDER BY w.impactLevel DESC, w.timestamp DESC")
    List<WeatherData> findAllOrderedByImpact();

    /**
     * Find weather data by impact level
     */
    List<WeatherData> findByImpactLevel(ImpactLevel impactLevel);

    /**
     * Find weather data with high or critical impact
     */
    @Query("SELECT w FROM WeatherData w WHERE w.impactLevel IN ('HIGH', 'CRITICAL') ORDER BY w.timestamp DESC")
    List<WeatherData> findHighImpactWeather();

    /**
     * Find recent weather data (within time range)
     */
    List<WeatherData> findByTimestampAfter(Instant after);

    /**
     * Find weather data affecting a specific future
     */
    @Query("SELECT w FROM WeatherData w WHERE :futureId MEMBER OF w.affectedFutures")
    List<WeatherData> findByAffectedFuture(String futureId);
}
