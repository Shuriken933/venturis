# Venturis API Documentation

## Base URL

```
http://localhost:8080/api
```

## Response Format

All endpoints return data wrapped in an `ApiResponse` object:

```json
{
  "success": true,
  "data": { ... },
  "message": "Optional message",
  "timestamp": "2024-01-15T10:30:00Z"
}
```

## Endpoints

### Futures Markets

#### Get All Futures

```http
GET /api/futures
```

**Query Parameters:**
- `commodityType` (optional): Filter by commodity type (AGRICULTURAL, ENERGY, METALS, LIVESTOCK, FINANCIAL)
- `region` (optional): Filter by region (NORTH_AMERICA, SOUTH_AMERICA, EUROPE, ASIA, AFRICA, MIDDLE_EAST, OCEANIA)
- `page` (optional, default: 0): Page number
- `size` (optional, default: 20): Page size

**Example:**
```bash
curl http://localhost:8080/api/futures?commodityType=ENERGY&page=0&size=10
```

**Response:**
```json
{
  "success": true,
  "data": {
    "content": [
      {
        "id": "future-005",
        "name": "Crude Oil WTI",
        "symbol": "CL",
        "commodityType": "ENERGY",
        "region": "NORTH_AMERICA",
        "latitude": 29.7604,
        "longitude": -95.3698,
        "currentPrice": 78.45,
        "previousClose": 77.80,
        "changePercent": 0.84,
        "volume": 450000,
        "openInterest": 1200000,
        "predictedLow": 75.00,
        "predictedMid": 79.00,
        "predictedHigh": 83.00,
        "confidence": 80,
        "trend": "BULLISH",
        "volatilityIndex": 45.8,
        "description": "West Texas Intermediate crude oil",
        "lastUpdated": "2024-01-15T10:00:00Z"
      }
    ],
    "page": 0,
    "size": 10,
    "totalElements": 12,
    "totalPages": 2
  },
  "timestamp": "2024-01-15T10:30:00Z"
}
```

#### Get Future by ID

```http
GET /api/futures/{id}
```

**Example:**
```bash
curl http://localhost:8080/api/futures/future-005
```

#### Get Future by Symbol

```http
GET /api/futures/symbol/{symbol}
```

**Example:**
```bash
curl http://localhost:8080/api/futures/symbol/CL
```

#### Get Top Gainers

```http
GET /api/futures/top-gainers?limit=5
```

#### Get Top Losers

```http
GET /api/futures/top-losers?limit=5
```

#### Get Most Volatile

```http
GET /api/futures/most-volatile?limit=5
```

#### Get Chart Data

```http
GET /api/futures/{id}/chart?timeframe=1M
```

**Query Parameters:**
- `timeframe`: 1D, 1W, 1M, 3M, 1Y, ALL

**Note:** This endpoint is a placeholder. Implementation requires time-series database integration.

#### Create/Update Future

```http
POST /api/futures
Content-Type: application/json

{
  "name": "Corn Futures",
  "symbol": "ZC",
  "commodityType": "AGRICULTURAL",
  "region": "NORTH_AMERICA",
  "latitude": 41.8781,
  "longitude": -87.6298,
  "currentPrice": 425.50,
  "previousClose": 420.00,
  "changePercent": 1.31,
  "volume": 150000,
  "openInterest": 450000,
  "trend": "BULLISH",
  "volatilityIndex": 35.5
}
```

---

### Weather Data

#### Get All Weather Data

```http
GET /api/weather
```

**Example:**
```bash
curl http://localhost:8080/api/weather
```

**Response:**
```json
{
  "success": true,
  "data": [
    {
      "id": "weather-001",
      "zoneId": "us-midwest",
      "zoneName": "US Midwest Corn Belt",
      "latitude": 41.8781,
      "longitude": -87.6298,
      "condition": "CLEAR",
      "temperature": 22.5,
      "humidity": 65.0,
      "precipitation": 0.0,
      "windSpeed": 15.0,
      "impactLevel": "LOW",
      "affectedFutures": ["future-001"],
      "timestamp": "2024-01-15T10:00:00Z"
    }
  ],
  "timestamp": "2024-01-15T10:30:00Z"
}
```

#### Get Weather by Zone

```http
GET /api/weather/zones/{zoneId}
```

#### Get High Impact Weather

```http
GET /api/weather/high-impact
```

#### Get Weather Affecting a Future

```http
GET /api/weather/future/{futureId}
```

---

### News & Sentiment

#### Get All News

```http
GET /api/news
```

**Query Parameters:**
- `sentiment` (optional): Filter by sentiment (VERY_POSITIVE, POSITIVE, NEUTRAL, NEGATIVE, VERY_NEGATIVE)
- `category` (optional): Filter by category
- `page` (optional, default: 0): Page number
- `size` (optional, default: 20): Page size

**Example:**
```bash
curl http://localhost:8080/api/news?sentiment=POSITIVE&page=0&size=10
```

**Response:**
```json
{
  "success": true,
  "data": {
    "content": [
      {
        "id": "news-001",
        "title": "Corn Prices Rally on Strong Export Demand",
        "summary": "US corn futures rose 2% as export sales exceeded expectations...",
        "source": "Bloomberg Commodities",
        "author": "John Smith",
        "url": "https://example.com/news/corn-rally",
        "imageUrl": "https://example.com/images/corn.jpg",
        "publishedAt": "2024-01-15T08:00:00Z",
        "sentiment": "POSITIVE",
        "correlatedFutures": ["future-001"],
        "categories": ["Agricultural", "Exports"],
        "impactScore": 85
      }
    ],
    "page": 0,
    "size": 10,
    "totalElements": 50,
    "totalPages": 5
  },
  "timestamp": "2024-01-15T10:30:00Z"
}
```

#### Get News by ID

```http
GET /api/news/{id}
```

#### Get News Correlated to Future

```http
GET /api/news/correlations/{futureId}
```

#### Get High Impact News

```http
GET /api/news/high-impact?minScore=70&limit=10
```

---

### Predictions

#### Get All Predictions

```http
GET /api/predictions
```

Returns latest predictions for all futures.

**Response:**
```json
{
  "success": true,
  "data": [
    {
      "id": "pred-001",
      "futureId": "future-001",
      "futureName": "Corn Futures",
      "predictionDate": "2024-01-15",
      "targetDate": "2024-02-14",
      "predictedLow": 415.00,
      "predictedMid": 430.00,
      "predictedHigh": 445.00,
      "confidence": 75,
      "trend": "BULLISH",
      "factors": [
        {
          "name": "Export Demand",
          "impact": 35,
          "description": "Strong export orders from Asian markets",
          "category": "DEMAND"
        }
      ],
      "accuracy": null,
      "modelVersion": "v1.2.3"
    }
  ],
  "timestamp": "2024-01-15T10:30:00Z"
}
```

#### Get Prediction by ID

```http
GET /api/predictions/{id}
```

#### Get Predictions by Future

```http
GET /api/predictions/future/{futureId}
```

#### Get Latest Prediction for Future

```http
GET /api/predictions/{futureId}/latest
```

#### Get High Confidence Predictions

```http
GET /api/predictions/high-confidence?minConfidence=80
```

---

### Dashboard

#### Get Dashboard Statistics

```http
GET /api/dashboard/stats
```

**Response:**
```json
{
  "success": true,
  "data": {
    "totalFutures": 12,
    "topGainers": [...],
    "topLosers": [...],
    "mostVolatile": [...],
    "highImpactNews": [...],
    "criticalWeatherAlerts": [...]
  },
  "timestamp": "2024-01-15T10:30:00Z"
}
```

---

## Error Responses

### 400 Bad Request

```json
{
  "success": false,
  "message": "Invalid commodity type: INVALID_TYPE",
  "timestamp": "2024-01-15T10:30:00Z"
}
```

### 404 Not Found

```json
{
  "success": false,
  "message": "Future not found with id: invalid-id",
  "timestamp": "2024-01-15T10:30:00Z"
}
```

### 500 Internal Server Error

```json
{
  "success": false,
  "message": "An unexpected error occurred",
  "timestamp": "2024-01-15T10:30:00Z"
}
```

---

## Interactive API Documentation

Once the backend is running, access the interactive Swagger UI at:

```
http://localhost:8080/swagger-ui.html
```

This provides a complete, interactive API documentation where you can test all endpoints directly from your browser.

## Rate Limiting

Currently not implemented. Future versions will include:
- 100 requests per minute per IP
- 1000 requests per hour per authenticated user

## Authentication

Currently not implemented. Future versions will use JWT tokens:

```http
Authorization: Bearer <jwt-token>
```

## CORS

Allowed origins are configured in `backend/src/main/java/com/venturis/config/CorsConfig.java`.

Default allowed origins:
- http://localhost:3000 (frontend dev server)
- http://localhost:8080 (backend)

## Best Practices

1. **Pagination**: Always use pagination for large datasets
2. **Filtering**: Use query parameters for filtering
3. **Error Handling**: Check `success` field in response
4. **Caching**: Consider caching frequently accessed data
5. **Versioning**: API versioning will be added in future releases (e.g., /api/v1/futures)
