package com.venturis.repository;

import com.venturis.model.NewsItem;
import com.venturis.model.Sentiment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

/**
 * News Item Repository
 *
 * Data access layer for NewsItem entities
 *
 * @author Venturis Team
 */
@Repository
public interface NewsItemRepository extends JpaRepository<NewsItem, String> {

    /**
     * Find news by sentiment
     */
    Page<NewsItem> findBySentiment(Sentiment sentiment, Pageable pageable);

    /**
     * Find news published after a specific time
     */
    Page<NewsItem> findByPublishedAtAfter(Instant after, Pageable pageable);

    /**
     * Find news by source
     */
    Page<NewsItem> findBySource(String source, Pageable pageable);

    /**
     * Find news correlated to a specific future
     */
    @Query("SELECT n FROM NewsItem n WHERE :futureId MEMBER OF n.correlatedFutures ORDER BY n.publishedAt DESC")
    List<NewsItem> findByCorrelatedFuture(String futureId);

    /**
     * Find high impact news (impact score above threshold)
     */
    @Query("SELECT n FROM NewsItem n WHERE n.impactScore >= :minScore ORDER BY n.impactScore DESC, n.publishedAt DESC")
    List<NewsItem> findHighImpactNews(Integer minScore, Pageable pageable);

    /**
     * Find recent news ordered by publication date
     */
    @Query("SELECT n FROM NewsItem n ORDER BY n.publishedAt DESC")
    Page<NewsItem> findAllOrderedByPublishedAt(Pageable pageable);

    /**
     * Find news by category
     */
    @Query("SELECT n FROM NewsItem n WHERE :category MEMBER OF n.categories ORDER BY n.publishedAt DESC")
    Page<NewsItem> findByCategory(String category, Pageable pageable);

    /**
     * Count news by sentiment
     */
    long countBySentiment(Sentiment sentiment);

    /**
     * Count news published after a specific time
     */
    long countByPublishedAtAfter(Instant after);
}
