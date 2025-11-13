package com.venturis.controller;

import com.venturis.dto.ApiResponse;
import com.venturis.model.NewsItem;
import com.venturis.model.Sentiment;
import com.venturis.service.NewsItemService;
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
 * News Item Controller
 *
 * REST API endpoints for news and sentiment analysis
 *
 * @author Venturis Team
 */
@RestController
@RequestMapping("/api/news")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "News", description = "News and sentiment analysis endpoints")
public class NewsItemController {

    private final NewsItemService newsItemService;

    /**
     * Get all news with optional filters
     *
     * GET /api/news?sentiment=POSITIVE&page=0&size=20
     */
    @GetMapping
    @Operation(summary = "Get all news", description = "Retrieve news items with optional filtering and pagination")
    public ResponseEntity<ApiResponse<Page<NewsItem>>> getAllNews(
            @Parameter(description = "Sentiment filter") @RequestParam(required = false) Sentiment sentiment,
            @Parameter(description = "Category filter") @RequestParam(required = false) String category,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size
    ) {
        log.info("GET /api/news - sentiment: {}, category: {}, page: {}, size: {}",
                 sentiment, category, page, size);

        Page<NewsItem> news = newsItemService.getAllNews(
                sentiment,
                category,
                PageRequest.of(page, size)
        );

        return ResponseEntity.ok(ApiResponse.success(news));
    }

    /**
     * Get news by ID
     *
     * GET /api/news/{id}
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get news by ID", description = "Retrieve detailed information for a specific news article")
    public ResponseEntity<ApiResponse<NewsItem>> getNewsById(
            @Parameter(description = "News ID") @PathVariable String id
    ) {
        log.info("GET /api/news/{}", id);
        NewsItem news = newsItemService.getNewsById(id);
        return ResponseEntity.ok(ApiResponse.success(news));
    }

    /**
     * Get news correlated to a specific future
     *
     * GET /api/news/correlations/{futureId}
     */
    @GetMapping("/correlations/{futureId}")
    @Operation(summary = "Get news by future", description = "Retrieve news articles correlated to a specific future")
    public ResponseEntity<ApiResponse<List<NewsItem>>> getNewsByFuture(
            @Parameter(description = "Future ID") @PathVariable String futureId
    ) {
        log.info("GET /api/news/correlations/{}", futureId);
        List<NewsItem> news = newsItemService.getNewsByFuture(futureId);
        return ResponseEntity.ok(ApiResponse.success(news));
    }

    /**
     * Get high impact news
     *
     * GET /api/news/high-impact?minScore=70&limit=10
     */
    @GetMapping("/high-impact")
    @Operation(summary = "Get high impact news", description = "Retrieve news with high impact scores")
    public ResponseEntity<ApiResponse<List<NewsItem>>> getHighImpactNews(
            @Parameter(description = "Minimum impact score") @RequestParam(defaultValue = "70") int minScore,
            @Parameter(description = "Number of results") @RequestParam(defaultValue = "10") int limit
    ) {
        log.info("GET /api/news/high-impact - minScore: {}, limit: {}", minScore, limit);
        List<NewsItem> news = newsItemService.getHighImpactNews(minScore, limit);
        return ResponseEntity.ok(ApiResponse.success(news));
    }

    /**
     * Create or update news item
     *
     * POST /api/news
     */
    @PostMapping
    @Operation(summary = "Create or update news", description = "Save a news article")
    public ResponseEntity<ApiResponse<NewsItem>> createOrUpdateNews(
            @RequestBody NewsItem newsItem
    ) {
        log.info("POST /api/news - title: {}", newsItem.getTitle());
        NewsItem saved = newsItemService.saveNewsItem(newsItem);
        return ResponseEntity.ok(ApiResponse.success(saved, "News item saved successfully"));
    }
}
