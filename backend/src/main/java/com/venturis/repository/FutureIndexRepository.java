package com.venturis.repository;

import com.venturis.model.CommodityType;
import com.venturis.model.FutureIndex;
import com.venturis.model.Region;
import com.venturis.model.TrendDirection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Future Index Repository
 *
 * Data access layer for FutureIndex entities
 *
 * @author Venturis Team
 */
@Repository
public interface FutureIndexRepository extends JpaRepository<FutureIndex, String> {

    /**
     * Find future by symbol
     */
    Optional<FutureIndex> findBySymbol(String symbol);

    /**
     * Find futures by commodity type
     */
    Page<FutureIndex> findByCommodityType(CommodityType commodityType, Pageable pageable);

    /**
     * Find futures by region
     */
    Page<FutureIndex> findByRegion(Region region, Pageable pageable);

    /**
     * Find futures by trend
     */
    List<FutureIndex> findByTrend(TrendDirection trend);

    /**
     * Find futures by commodity type and region
     */
    Page<FutureIndex> findByCommodityTypeAndRegion(
            CommodityType commodityType,
            Region region,
            Pageable pageable
    );

    /**
     * Find top gainers (highest positive change percent)
     */
    @Query("SELECT f FROM FutureIndex f WHERE f.changePercent > 0 ORDER BY f.changePercent DESC")
    List<FutureIndex> findTopGainers(Pageable pageable);

    /**
     * Find top losers (highest negative change percent)
     */
    @Query("SELECT f FROM FutureIndex f WHERE f.changePercent < 0 ORDER BY f.changePercent ASC")
    List<FutureIndex> findTopLosers(Pageable pageable);

    /**
     * Find most volatile futures
     */
    @Query("SELECT f FROM FutureIndex f ORDER BY f.volatilityIndex DESC")
    List<FutureIndex> findMostVolatile(Pageable pageable);

    /**
     * Find futures by volatility range
     */
    List<FutureIndex> findByVolatilityIndexBetween(Double minVolatility, Double maxVolatility);

    /**
     * Count futures by commodity type
     */
    long countByCommodityType(CommodityType commodityType);

    /**
     * Count futures by region
     */
    long countByRegion(Region region);
}
