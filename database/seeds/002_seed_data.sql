-- Venturis Seed Data
-- Sample data for development and testing

-- ============================================================
-- Future Indices - Sample Data
-- ============================================================

INSERT INTO future_indices (id, name, symbol, commodity_type, region, latitude, longitude,
                            current_price, previous_close, change_percent, volume, open_interest,
                            predicted_low, predicted_mid, predicted_high, confidence, trend,
                            volatility_index, description, last_updated)
VALUES
-- Agricultural
('future-001', 'Corn Futures', 'ZC', 'AGRICULTURAL', 'NORTH_AMERICA', 41.8781, -87.6298,
 425.50, 420.00, 1.31, 150000, 450000, 415.00, 430.00, 445.00, 75, 'BULLISH', 35.5,
 'Corn futures trading on CME', CURRENT_TIMESTAMP),

('future-002', 'Wheat Futures', 'ZW', 'AGRICULTURAL', 'NORTH_AMERICA', 38.9072, -77.0369,
 650.25, 655.00, -0.72, 120000, 380000, 640.00, 655.00, 670.00, 68, 'BEARISH', 42.3,
 'Wheat futures on CME', CURRENT_TIMESTAMP),

('future-003', 'Soybeans Futures', 'ZS', 'AGRICULTURAL', 'SOUTH_AMERICA', -23.5505, -46.6333,
 1150.00, 1145.00, 0.44, 180000, 520000, 1140.00, 1160.00, 1180.00, 72, 'BULLISH', 38.7,
 'Soybean futures from Brazil', CURRENT_TIMESTAMP),

('future-004', 'Coffee Futures', 'KC', 'AGRICULTURAL', 'SOUTH_AMERICA', -3.4653, -62.2159,
 185.75, 188.50, -1.46, 95000, 280000, 180.00, 187.00, 194.00, 65, 'VOLATILE', 51.2,
 'Coffee futures from Amazon region', CURRENT_TIMESTAMP),

-- Energy
('future-005', 'Crude Oil WTI', 'CL', 'ENERGY', 'NORTH_AMERICA', 29.7604, -95.3698,
 78.45, 77.80, 0.84, 450000, 1200000, 75.00, 79.00, 83.00, 80, 'BULLISH', 45.8,
 'West Texas Intermediate crude oil', CURRENT_TIMESTAMP),

('future-006', 'Natural Gas', 'NG', 'ENERGY', 'NORTH_AMERICA', 40.7128, -74.0060,
 2.85, 2.92, -2.40, 380000, 950000, 2.70, 2.90, 3.10, 70, 'VOLATILE', 62.5,
 'Natural gas futures', CURRENT_TIMESTAMP),

('future-007', 'Brent Crude Oil', 'BZ', 'ENERGY', 'EUROPE', 51.5074, -0.1278,
 82.30, 81.95, 0.43, 420000, 1150000, 79.00, 83.00, 87.00, 78, 'BULLISH', 43.2,
 'Brent crude oil from North Sea', CURRENT_TIMESTAMP),

-- Metals
('future-008', 'Gold Futures', 'GC', 'METALS', 'NORTH_AMERICA', 40.7128, -74.0060,
 1985.50, 1978.00, 0.38, 280000, 850000, 1970.00, 1990.00, 2010.00, 82, 'NEUTRAL', 28.5,
 'Gold futures on COMEX', CURRENT_TIMESTAMP),

('future-009', 'Silver Futures', 'SI', 'METALS', 'NORTH_AMERICA', 40.7128, -74.0060,
 24.35, 24.10, 1.04, 150000, 480000, 23.50, 24.50, 25.50, 75, 'BULLISH', 48.3,
 'Silver futures on COMEX', CURRENT_TIMESTAMP),

('future-010', 'Copper Futures', 'HG', 'METALS', 'ASIA', 31.2304, 121.4737,
 3.85, 3.92, -1.79, 200000, 620000, 3.70, 3.88, 4.05, 68, 'BEARISH', 52.1,
 'Copper futures from China', CURRENT_TIMESTAMP),

-- Livestock
('future-011', 'Live Cattle', 'LE', 'LIVESTOCK', 'NORTH_AMERICA', 35.2271, -101.8313,
 135.75, 134.50, 0.93, 85000, 240000, 132.00, 136.00, 140.00, 70, 'BULLISH', 32.8,
 'Live cattle futures', CURRENT_TIMESTAMP),

('future-012', 'Lean Hogs', 'HE', 'LIVESTOCK', 'NORTH_AMERICA', 41.2565, -95.9345,
 87.25, 88.00, -0.85, 72000, 210000, 84.00, 88.00, 92.00, 68, 'NEUTRAL', 41.5,
 'Lean hog futures', CURRENT_TIMESTAMP);

-- ============================================================
-- Weather Data - Sample Data
-- ============================================================

INSERT INTO weather_data (id, zone_id, zone_name, latitude, longitude, condition,
                         temperature, humidity, precipitation, wind_speed, impact_level, timestamp)
VALUES
('weather-001', 'us-midwest', 'US Midwest Corn Belt', 41.8781, -87.6298,
 'CLEAR', 22.5, 65.0, 0.0, 15.0, 'LOW', CURRENT_TIMESTAMP),

('weather-002', 'brazil-soybean', 'Brazil Soybean Region', -23.5505, -46.6333,
 'RAINY', 28.0, 85.0, 25.0, 20.0, 'MODERATE', CURRENT_TIMESTAMP),

('weather-003', 'amazon-coffee', 'Amazon Coffee Region', -3.4653, -62.2159,
 'DROUGHT', 35.0, 45.0, 0.0, 10.0, 'HIGH', CURRENT_TIMESTAMP),

('weather-004', 'texas-oil', 'Texas Oil Region', 29.7604, -95.3698,
 'STORMY', 18.0, 78.0, 50.0, 45.0, 'CRITICAL', CURRENT_TIMESTAMP),

('weather-005', 'north-sea', 'North Sea Oil Region', 51.5074, -0.1278,
 'CLOUDY', 12.0, 82.0, 5.0, 30.0, 'LOW', CURRENT_TIMESTAMP);

-- Link weather to affected futures
INSERT INTO weather_affected_futures (weather_id, future_id) VALUES
('weather-001', 'future-001'), -- Midwest affects corn
('weather-002', 'future-003'), -- Brazil affects soybeans
('weather-003', 'future-004'), -- Amazon affects coffee
('weather-004', 'future-005'), -- Texas affects WTI oil
('weather-005', 'future-007'); -- North Sea affects Brent

-- ============================================================
-- News Items - Sample Data
-- ============================================================

INSERT INTO news_items (id, title, summary, content, source, author, url, image_url,
                       published_at, sentiment, impact_score)
VALUES
('news-001', 'Corn Prices Rally on Strong Export Demand',
 'US corn futures rose 2% as export sales exceeded expectations, driven by increased demand from Asia.',
 'Full article content here...', 'Bloomberg Commodities', 'John Smith',
 'https://example.com/news/corn-rally', 'https://example.com/images/corn.jpg',
 CURRENT_TIMESTAMP - INTERVAL '2 hours', 'POSITIVE', 85),

('news-002', 'OPEC+ Announces Production Cut Extension',
 'Major oil producers agree to extend production cuts through Q2 2024, supporting crude oil prices.',
 'Full article content here...', 'Reuters Energy', 'Jane Doe',
 'https://example.com/news/opec-cuts', 'https://example.com/images/oil.jpg',
 CURRENT_TIMESTAMP - INTERVAL '5 hours', 'VERY_POSITIVE', 92),

('news-003', 'Drought Conditions Worsen in Amazon Coffee Region',
 'Extended dry weather threatens coffee production in Brazil, potentially impacting global supply.',
 'Full article content here...', 'Agricultural Times', 'Carlos Silva',
 'https://example.com/news/coffee-drought', 'https://example.com/images/coffee.jpg',
 CURRENT_TIMESTAMP - INTERVAL '1 hour', 'NEGATIVE', 78),

('news-004', 'Gold Holds Steady Amid Economic Uncertainty',
 'Gold prices remain stable as investors seek safe-haven assets amid mixed economic signals.',
 'Full article content here...', 'Financial Times', 'Sarah Johnson',
 'https://example.com/news/gold-stable', 'https://example.com/images/gold.jpg',
 CURRENT_TIMESTAMP - INTERVAL '3 hours', 'NEUTRAL', 65),

('news-005', 'China Copper Demand Shows Signs of Recovery',
 'Chinese manufacturing data suggests increased copper consumption in coming months.',
 'Full article content here...', 'Metal Market Monitor', 'Li Wei',
 'https://example.com/news/copper-china', 'https://example.com/images/copper.jpg',
 CURRENT_TIMESTAMP - INTERVAL '4 hours', 'POSITIVE', 72);

-- Link news to correlated futures
INSERT INTO news_correlated_futures (news_id, future_id) VALUES
('news-001', 'future-001'), -- Corn news
('news-002', 'future-005'), -- Oil news (WTI)
('news-002', 'future-007'), -- Oil news (Brent)
('news-003', 'future-004'), -- Coffee news
('news-004', 'future-008'), -- Gold news
('news-005', 'future-010'); -- Copper news

-- Add categories
INSERT INTO news_categories (news_id, category) VALUES
('news-001', 'Agricultural'),
('news-001', 'Exports'),
('news-002', 'Energy'),
('news-002', 'OPEC'),
('news-003', 'Agricultural'),
('news-003', 'Weather'),
('news-004', 'Metals'),
('news-004', 'Safe Haven'),
('news-005', 'Metals'),
('news-005', 'Manufacturing');

-- ============================================================
-- Predictions - Sample Data
-- ============================================================

INSERT INTO predictions (id, future_id, future_name, prediction_date, target_date,
                        predicted_low, predicted_mid, predicted_high, confidence,
                        trend, accuracy, model_version)
VALUES
('pred-001', 'future-001', 'Corn Futures', CURRENT_DATE, CURRENT_DATE + INTERVAL '30 days',
 415.00, 430.00, 445.00, 75, 'BULLISH', NULL, 'v1.2.3'),

('pred-002', 'future-005', 'Crude Oil WTI', CURRENT_DATE, CURRENT_DATE + INTERVAL '30 days',
 75.00, 79.00, 83.00, 80, 'BULLISH', NULL, 'v1.2.3'),

('pred-003', 'future-008', 'Gold Futures', CURRENT_DATE, CURRENT_DATE + INTERVAL '30 days',
 1970.00, 1990.00, 2010.00, 82, 'NEUTRAL', NULL, 'v1.2.3'),

('pred-004', 'future-004', 'Coffee Futures', CURRENT_DATE, CURRENT_DATE + INTERVAL '30 days',
 180.00, 187.00, 194.00, 65, 'VOLATILE', NULL, 'v1.2.3'),

('pred-005', 'future-010', 'Copper Futures', CURRENT_DATE, CURRENT_DATE + INTERVAL '30 days',
 3.70, 3.88, 4.05, 68, 'BEARISH', NULL, 'v1.2.3');

-- Add prediction factors
INSERT INTO prediction_factors (prediction_id, name, impact, description, category) VALUES
('pred-001', 'Export Demand', 35, 'Strong export orders from Asian markets', 'DEMAND'),
('pred-001', 'Weather Conditions', 20, 'Favorable weather in US Midwest', 'WEATHER'),
('pred-001', 'Dollar Weakness', 15, 'Weakening USD supports commodity prices', 'TECHNICAL'),

('pred-002', 'OPEC Production Cuts', 45, 'Extended production cuts supporting prices', 'PRODUCTION'),
('pred-002', 'Global Demand', 25, 'Recovering global oil demand', 'DEMAND'),
('pred-002', 'Geopolitical Tensions', 18, 'Middle East tensions adding risk premium', 'GEOPOLITICAL'),

('pred-003', 'Economic Uncertainty', 30, 'Mixed economic signals driving safe-haven demand', 'SENTIMENT'),
('pred-003', 'Interest Rates', -15, 'Rising rates pressuring non-yielding assets', 'TECHNICAL'),
('pred-003', 'Dollar Strength', -10, 'Strong USD weighing on gold prices', 'TECHNICAL'),

('pred-004', 'Drought Impact', -40, 'Severe drought conditions in Brazil', 'WEATHER'),
('pred-004', 'Supply Concerns', -25, 'Projected production shortfall', 'PRODUCTION'),
('pred-004', 'Demand Growth', 20, 'Increasing global coffee consumption', 'DEMAND'),

('pred-005', 'China Manufacturing', 35, 'Improving Chinese manufacturing PMI', 'DEMAND'),
('pred-005', 'Supply Surplus', -20, 'Excess copper supply in market', 'PRODUCTION'),
('pred-005', 'Construction Activity', 15, 'Rising construction activity in Asia', 'DEMAND');
