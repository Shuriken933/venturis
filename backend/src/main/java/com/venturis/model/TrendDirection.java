package com.venturis.model;

/**
 * Trend Direction Enumeration
 *
 * Indicates the market trend direction for a futures contract
 */
public enum TrendDirection {
    /**
     * Upward trend (rising prices)
     */
    BULLISH,

    /**
     * Downward trend (falling prices)
     */
    BEARISH,

    /**
     * No clear trend
     */
    NEUTRAL,

    /**
     * High volatility with rapid price changes
     */
    VOLATILE
}
