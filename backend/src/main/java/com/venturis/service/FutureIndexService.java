package com.venturis.service;

import com.venturis.model.CommodityType;
import com.venturis.model.FutureIndex;
import com.venturis.model.Region;
import com.venturis.repository.FutureIndexRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Future Index Service
 *
 * Business logic for managing futures market data
 *
 * @author Venturis Team
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class FutureIndexService {

    private final FutureIndexRepository futureIndexRepository;

    /**
     * Get all futures with optional filtering
     *
     * @param commodityType Optional commodity type filter
     * @param region Optional region filter
     * @param pageable Pagination parameters
     * @return Page of futures
     */
    public Page<FutureIndex> getAllFutures(
            CommodityType commodityType,
            Region region,
            Pageable pageable
    ) {
        log.debug("Getting futures with filters - commodityType: {}, region: {}", commodityType, region);

        if (commodityType != null && region != null) {
            return futureIndexRepository.findByCommodityTypeAndRegion(commodityType, region, pageable);
        } else if (commodityType != null) {
            return futureIndexRepository.findByCommodityType(commodityType, pageable);
        } else if (region != null) {
            return futureIndexRepository.findByRegion(region, pageable);
        } else {
            return futureIndexRepository.findAll(pageable);
        }
    }

    /**
     * Get future by ID
     *
     * @param id Future ID
     * @return FutureIndex
     * @throws RuntimeException if not found
     */
    public FutureIndex getFutureById(String id) {
        log.debug("Getting future by ID: {}", id);
        return futureIndexRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Future not found with id: " + id));
    }

    /**
     * Get future by symbol
     *
     * @param symbol Trading symbol
     * @return FutureIndex
     * @throws RuntimeException if not found
     */
    public FutureIndex getFutureBySymbol(String symbol) {
        log.debug("Getting future by symbol: {}", symbol);
        return futureIndexRepository.findBySymbol(symbol)
                .orElseThrow(() -> new RuntimeException("Future not found with symbol: " + symbol));
    }

    /**
     * Get top gainers
     *
     * @param limit Number of results
     * @return List of top gainers
     */
    public List<FutureIndex> getTopGainers(int limit) {
        log.debug("Getting top {} gainers", limit);
        return futureIndexRepository.findTopGainers(PageRequest.of(0, limit));
    }

    /**
     * Get top losers
     *
     * @param limit Number of results
     * @return List of top losers
     */
    public List<FutureIndex> getTopLosers(int limit) {
        log.debug("Getting top {} losers", limit);
        return futureIndexRepository.findTopLosers(PageRequest.of(0, limit));
    }

    /**
     * Get most volatile futures
     *
     * @param limit Number of results
     * @return List of most volatile futures
     */
    public List<FutureIndex> getMostVolatile(int limit) {
        log.debug("Getting {} most volatile futures", limit);
        return futureIndexRepository.findMostVolatile(PageRequest.of(0, limit));
    }

    /**
     * Get futures by volatility range
     *
     * @param minVolatility Minimum volatility
     * @param maxVolatility Maximum volatility
     * @return List of futures
     */
    public List<FutureIndex> getFuturesByVolatilityRange(Double minVolatility, Double maxVolatility) {
        log.debug("Getting futures with volatility between {} and {}", minVolatility, maxVolatility);
        return futureIndexRepository.findByVolatilityIndexBetween(minVolatility, maxVolatility);
    }

    /**
     * Create or update a future
     *
     * @param futureIndex Future to save
     * @return Saved future
     */
    @Transactional
    public FutureIndex saveFuture(FutureIndex futureIndex) {
        log.info("Saving future: {}", futureIndex.getSymbol());
        return futureIndexRepository.save(futureIndex);
    }

    /**
     * Delete a future
     *
     * @param id Future ID
     */
    @Transactional
    public void deleteFuture(String id) {
        log.info("Deleting future with ID: {}", id);
        futureIndexRepository.deleteById(id);
    }

    /**
     * Get total count of futures
     *
     * @return Total count
     */
    public long getTotalCount() {
        return futureIndexRepository.count();
    }

    /**
     * Get count by commodity type
     *
     * @param commodityType Commodity type
     * @return Count
     */
    public long getCountByCommodityType(CommodityType commodityType) {
        return futureIndexRepository.countByCommodityType(commodityType);
    }

    /**
     * Get count by region
     *
     * @param region Region
     * @return Count
     */
    public long getCountByRegion(Region region) {
        return futureIndexRepository.countByRegion(region);
    }
}
