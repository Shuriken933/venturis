package com.venturis.service;

import com.venturis.model.NewsItem;
import com.venturis.model.Sentiment;
import com.venturis.repository.NewsItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * News Item Service
 *
 * Business logic for managing news items and sentiment analysis
 *
 * @author Venturis Team
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class NewsItemService {

    private final NewsItemRepository newsItemRepository;

    /**
     * Get all news with optional filters
     *
     * @param sentiment Optional sentiment filter
     * @param category Optional category filter
     * @param pageable Pagination parameters
     * @return Page of news items
     */
    public Page<NewsItem> getAllNews(Sentiment sentiment, String category, Pageable pageable) {
        log.debug("Getting news with filters - sentiment: {}, category: {}", sentiment, category);

        if (sentiment != null) {
            return newsItemRepository.findBySentiment(sentiment, pageable);
        } else if (category != null) {
            return newsItemRepository.findByCategory(category, pageable);
        } else {
            return newsItemRepository.findAllOrderedByPublishedAt(pageable);
        }
    }

    /**
     * Get news by ID
     *
     * @param id News ID
     * @return NewsItem
     * @throws RuntimeException if not found
     */
    public NewsItem getNewsById(String id) {
        log.debug("Getting news by ID: {}", id);
        return newsItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("News not found with id: " + id));
    }

    /**
     * Get news correlated to a specific future
     *
     * @param futureId Future ID
     * @return List of news items
     */
    public List<NewsItem> getNewsByFuture(String futureId) {
        log.debug("Getting news correlated to future: {}", futureId);
        return newsItemRepository.findByCorrelatedFuture(futureId);
    }

    /**
     * Get high impact news
     *
     * @param minScore Minimum impact score
     * @param limit Number of results
     * @return List of high impact news
     */
    public List<NewsItem> getHighImpactNews(int minScore, int limit) {
        log.debug("Getting high impact news with min score: {}", minScore);
        return newsItemRepository.findHighImpactNews(minScore, PageRequest.of(0, limit));
    }

    /**
     * Get recent news
     *
     * @param hoursAgo Number of hours to look back
     * @param pageable Pagination parameters
     * @return Page of news items
     */
    public Page<NewsItem> getRecentNews(int hoursAgo, Pageable pageable) {
        Instant cutoff = Instant.now().minusSeconds(hoursAgo * 3600L);
        log.debug("Getting news since: {}", cutoff);
        return newsItemRepository.findByPublishedAtAfter(cutoff, pageable);
    }

    /**
     * Save news item
     *
     * @param newsItem News item to save
     * @return Saved news item
     */
    @Transactional
    public NewsItem saveNewsItem(NewsItem newsItem) {
        log.info("Saving news item: {}", newsItem.getTitle());
        return newsItemRepository.save(newsItem);
    }

    /**
     * Delete news item
     *
     * @param id News ID
     */
    @Transactional
    public void deleteNewsItem(String id) {
        log.info("Deleting news item with ID: {}", id);
        newsItemRepository.deleteById(id);
    }

    /**
     * Get count by sentiment
     *
     * @param sentiment Sentiment type
     * @return Count
     */
    public long getCountBySentiment(Sentiment sentiment) {
        return newsItemRepository.countBySentiment(sentiment);
    }
}
