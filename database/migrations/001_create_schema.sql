-- Venturis Database Schema
-- PostgreSQL 15+
--
-- This script creates the initial database schema for the Venturis application

-- Create database (run as superuser)
-- CREATE DATABASE venturis;
-- CREATE USER venturis WITH PASSWORD 'venturis123';
-- GRANT ALL PRIVILEGES ON DATABASE venturis TO venturis;

-- Connect to venturis database
-- \c venturis

-- Enable UUID extension
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- ============================================================
-- Future Indices Table
-- ============================================================

CREATE TABLE IF NOT EXISTS future_indices (
    id VARCHAR(255) PRIMARY KEY DEFAULT uuid_generate_v4()::VARCHAR,
    name VARCHAR(255) NOT NULL,
    symbol VARCHAR(50) NOT NULL UNIQUE,
    commodity_type VARCHAR(50) NOT NULL,
    region VARCHAR(50) NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    current_price DOUBLE PRECISION NOT NULL,
    previous_close DOUBLE PRECISION NOT NULL,
    change_percent DOUBLE PRECISION NOT NULL,
    volume BIGINT NOT NULL,
    open_interest BIGINT NOT NULL,
    predicted_low DOUBLE PRECISION,
    predicted_mid DOUBLE PRECISION,
    predicted_high DOUBLE PRECISION,
    confidence INTEGER,
    trend VARCHAR(50),
    volatility_index DOUBLE PRECISION NOT NULL,
    description TEXT,
    last_updated TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_commodity_type CHECK (commodity_type IN ('AGRICULTURAL', 'ENERGY', 'METALS', 'LIVESTOCK', 'FINANCIAL')),
    CONSTRAINT chk_region CHECK (region IN ('NORTH_AMERICA', 'SOUTH_AMERICA', 'EUROPE', 'ASIA', 'AFRICA', 'MIDDLE_EAST', 'OCEANIA')),
    CONSTRAINT chk_trend CHECK (trend IN ('BULLISH', 'BEARISH', 'NEUTRAL', 'VOLATILE'))
);

CREATE INDEX idx_future_commodity_type ON future_indices(commodity_type);
CREATE INDEX idx_future_region ON future_indices(region);
CREATE INDEX idx_future_trend ON future_indices(trend);
CREATE INDEX idx_future_volatility ON future_indices(volatility_index);
CREATE INDEX idx_future_change_percent ON future_indices(change_percent);

-- ============================================================
-- Weather Data Table
-- ============================================================

CREATE TABLE IF NOT EXISTS weather_data (
    id VARCHAR(255) PRIMARY KEY DEFAULT uuid_generate_v4()::VARCHAR,
    zone_id VARCHAR(100) NOT NULL,
    zone_name VARCHAR(255) NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    condition VARCHAR(50) NOT NULL,
    temperature DOUBLE PRECISION NOT NULL,
    humidity DOUBLE PRECISION NOT NULL,
    precipitation DOUBLE PRECISION NOT NULL,
    wind_speed DOUBLE PRECISION NOT NULL,
    impact_level VARCHAR(50) NOT NULL,
    timestamp TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_condition CHECK (condition IN ('CLEAR', 'CLOUDY', 'RAINY', 'STORMY', 'SNOWY', 'DROUGHT', 'EXTREME_HEAT', 'EXTREME_COLD')),
    CONSTRAINT chk_impact_level CHECK (impact_level IN ('NONE', 'LOW', 'MODERATE', 'HIGH', 'CRITICAL'))
);

CREATE INDEX idx_weather_zone ON weather_data(zone_id);
CREATE INDEX idx_weather_impact ON weather_data(impact_level);
CREATE INDEX idx_weather_timestamp ON weather_data(timestamp);

CREATE TABLE IF NOT EXISTS weather_affected_futures (
    weather_id VARCHAR(255) NOT NULL REFERENCES weather_data(id) ON DELETE CASCADE,
    future_id VARCHAR(255) NOT NULL,
    PRIMARY KEY (weather_id, future_id)
);

-- ============================================================
-- News Items Table
-- ============================================================

CREATE TABLE IF NOT EXISTS news_items (
    id VARCHAR(255) PRIMARY KEY DEFAULT uuid_generate_v4()::VARCHAR,
    title VARCHAR(500) NOT NULL,
    summary VARCHAR(1000) NOT NULL,
    content TEXT,
    source VARCHAR(255) NOT NULL,
    author VARCHAR(255),
    url VARCHAR(1000) NOT NULL,
    image_url VARCHAR(1000),
    published_at TIMESTAMP NOT NULL,
    sentiment VARCHAR(50) NOT NULL,
    impact_score INTEGER NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_sentiment CHECK (sentiment IN ('VERY_POSITIVE', 'POSITIVE', 'NEUTRAL', 'NEGATIVE', 'VERY_NEGATIVE')),
    CONSTRAINT chk_impact_score CHECK (impact_score >= 0 AND impact_score <= 100)
);

CREATE INDEX idx_news_published_at ON news_items(published_at DESC);
CREATE INDEX idx_news_sentiment ON news_items(sentiment);
CREATE INDEX idx_news_impact_score ON news_items(impact_score DESC);
CREATE INDEX idx_news_source ON news_items(source);

CREATE TABLE IF NOT EXISTS news_correlated_futures (
    news_id VARCHAR(255) NOT NULL REFERENCES news_items(id) ON DELETE CASCADE,
    future_id VARCHAR(255) NOT NULL,
    PRIMARY KEY (news_id, future_id)
);

CREATE TABLE IF NOT EXISTS news_categories (
    news_id VARCHAR(255) NOT NULL REFERENCES news_items(id) ON DELETE CASCADE,
    category VARCHAR(100) NOT NULL,
    PRIMARY KEY (news_id, category)
);

-- ============================================================
-- Predictions Table
-- ============================================================

CREATE TABLE IF NOT EXISTS predictions (
    id VARCHAR(255) PRIMARY KEY DEFAULT uuid_generate_v4()::VARCHAR,
    future_id VARCHAR(255) NOT NULL,
    future_name VARCHAR(255) NOT NULL,
    prediction_date DATE NOT NULL,
    target_date DATE NOT NULL,
    predicted_low DOUBLE PRECISION NOT NULL,
    predicted_mid DOUBLE PRECISION NOT NULL,
    predicted_high DOUBLE PRECISION NOT NULL,
    confidence INTEGER NOT NULL,
    trend VARCHAR(50) NOT NULL,
    accuracy DOUBLE PRECISION,
    model_version VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_prediction_trend CHECK (trend IN ('BULLISH', 'BEARISH', 'NEUTRAL', 'VOLATILE')),
    CONSTRAINT chk_prediction_confidence CHECK (confidence >= 0 AND confidence <= 100)
);

CREATE INDEX idx_prediction_future ON predictions(future_id);
CREATE INDEX idx_prediction_date ON predictions(prediction_date);
CREATE INDEX idx_prediction_target ON predictions(target_date);
CREATE INDEX idx_prediction_confidence ON predictions(confidence DESC);

CREATE TABLE IF NOT EXISTS prediction_factors (
    prediction_id VARCHAR(255) NOT NULL REFERENCES predictions(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    impact INTEGER NOT NULL,
    description TEXT,
    category VARCHAR(100),
    CONSTRAINT chk_factor_impact CHECK (impact >= -100 AND impact <= 100)
);

CREATE INDEX idx_factor_prediction ON prediction_factors(prediction_id);

-- ============================================================
-- Comments and Metadata
-- ============================================================

COMMENT ON TABLE future_indices IS 'Futures market contracts with pricing and prediction data';
COMMENT ON TABLE weather_data IS 'Weather information for production zones affecting futures';
COMMENT ON TABLE news_items IS 'News articles with sentiment analysis and market correlations';
COMMENT ON TABLE predictions IS 'ML-generated predictions for futures prices';

-- Grant permissions to venturis user
-- GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO venturis;
-- GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO venturis;
