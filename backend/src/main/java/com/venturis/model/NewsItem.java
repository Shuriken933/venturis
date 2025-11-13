package com.venturis.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * News Item Entity
 *
 * Represents a news article or event that may correlate with futures market movements
 *
 * @author Venturis Team
 */
@Entity
@Table(name = "news_items")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    /**
     * News article title
     */
    @Column(nullable = false, length = 500)
    private String title;

    /**
     * Brief summary
     */
    @Column(nullable = false, length = 1000)
    private String summary;

    /**
     * Full content (optional)
     */
    @Column(length = 5000)
    private String content;

    /**
     * News source
     */
    @Column(nullable = false)
    private String source;

    /**
     * Author name (optional)
     */
    private String author;

    /**
     * Original article URL
     */
    @Column(nullable = false, length = 1000)
    private String url;

    /**
     * Image URL (optional)
     */
    @Column(length = 1000)
    private String imageUrl;

    /**
     * Publication timestamp
     */
    @Column(nullable = false)
    private Instant publishedAt;

    /**
     * Sentiment analysis result
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Sentiment sentiment;

    /**
     * IDs of correlated futures
     */
    @ElementCollection
    @CollectionTable(name = "news_correlated_futures", joinColumns = @JoinColumn(name = "news_id"))
    @Column(name = "future_id")
    @Builder.Default
    private List<String> correlatedFutures = new ArrayList<>();

    /**
     * News categories/tags
     */
    @ElementCollection
    @CollectionTable(name = "news_categories", joinColumns = @JoinColumn(name = "news_id"))
    @Column(name = "category")
    @Builder.Default
    private List<String> categories = new ArrayList<>();

    /**
     * Impact score (0-100)
     */
    @Column(nullable = false)
    private Integer impactScore;

    /**
     * Creation timestamp
     */
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }
}
