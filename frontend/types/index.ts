/**
 * Venturis Type Definitions
 *
 * This file contains all TypeScript interfaces and types used throughout the application.
 */

// ============================================================
// Commodity & Futures Types
// ============================================================

/**
 * Commodity categories
 */
export enum CommodityType {
  AGRICULTURAL = 'AGRICULTURAL',
  ENERGY = 'ENERGY',
  METALS = 'METALS',
  LIVESTOCK = 'LIVESTOCK',
  FINANCIAL = 'FINANCIAL'
}

/**
 * Geographic regions
 */
export enum Region {
  NORTH_AMERICA = 'NORTH_AMERICA',
  SOUTH_AMERICA = 'SOUTH_AMERICA',
  EUROPE = 'EUROPE',
  ASIA = 'ASIA',
  AFRICA = 'AFRICA',
  MIDDLE_EAST = 'MIDDLE_EAST',
  OCEANIA = 'OCEANIA'
}

/**
 * Market trend direction
 */
export enum TrendDirection {
  BULLISH = 'BULLISH',
  BEARISH = 'BEARISH',
  NEUTRAL = 'NEUTRAL',
  VOLATILE = 'VOLATILE'
}

/**
 * Geographic coordinates
 */
export interface Coordinates {
  latitude: number
  longitude: number
}

/**
 * Price prediction range
 */
export interface PredictionRange {
  low: number
  mid: number
  high: number
  confidence: number // 0-100 percentage
}

/**
 * Futures market index
 */
export interface FutureIndex {
  id: string
  name: string
  symbol: string
  commodityType: CommodityType
  region: Region
  coordinates: Coordinates
  currentPrice: number
  previousClose: number
  changePercent: number
  volume: number
  openInterest: number
  predictedRange: PredictionRange
  trend: TrendDirection
  volatilityIndex: number
  lastUpdated: string
  description?: string
}

/**
 * Historical price data point
 */
export interface PriceDataPoint {
  timestamp: string
  open: number
  high: number
  low: number
  close: number
  volume: number
}

/**
 * Chart data for futures
 */
export interface ChartData {
  futureId: string
  timeframe: string
  data: PriceDataPoint[]
  predictions?: PredictionDataPoint[]
}

/**
 * Prediction data point
 */
export interface PredictionDataPoint {
  timestamp: string
  predictedLow: number
  predictedMid: number
  predictedHigh: number
  confidence: number
}

// ============================================================
// Weather Types
// ============================================================

/**
 * Weather condition types
 */
export enum WeatherCondition {
  CLEAR = 'CLEAR',
  CLOUDY = 'CLOUDY',
  RAINY = 'RAINY',
  STORMY = 'STORMY',
  SNOWY = 'SNOWY',
  DROUGHT = 'DROUGHT',
  EXTREME_HEAT = 'EXTREME_HEAT',
  EXTREME_COLD = 'EXTREME_COLD'
}

/**
 * Weather impact level
 */
export enum ImpactLevel {
  NONE = 'NONE',
  LOW = 'LOW',
  MODERATE = 'MODERATE',
  HIGH = 'HIGH',
  CRITICAL = 'CRITICAL'
}

/**
 * Weather data for a production zone
 */
export interface WeatherData {
  id: string
  zoneId: string
  zoneName: string
  coordinates: Coordinates
  condition: WeatherCondition
  temperature: number
  humidity: number
  precipitation: number
  windSpeed: number
  forecast: WeatherForecast[]
  impactLevel: ImpactLevel
  affectedFutures: string[] // Array of future IDs
  timestamp: string
}

/**
 * Weather forecast data
 */
export interface WeatherForecast {
  date: string
  condition: WeatherCondition
  tempHigh: number
  tempLow: number
  precipitationChance: number
  impactLevel: ImpactLevel
}

// ============================================================
// News & Sentiment Types
// ============================================================

/**
 * News sentiment
 */
export enum Sentiment {
  VERY_POSITIVE = 'VERY_POSITIVE',
  POSITIVE = 'POSITIVE',
  NEUTRAL = 'NEUTRAL',
  NEGATIVE = 'NEGATIVE',
  VERY_NEGATIVE = 'VERY_NEGATIVE'
}

/**
 * News article/item
 */
export interface NewsItem {
  id: string
  title: string
  summary: string
  content?: string
  source: string
  author?: string
  url: string
  imageUrl?: string
  publishedAt: string
  sentiment: Sentiment
  correlatedFutures: string[] // Array of future IDs
  categories: string[]
  impactScore: number // 0-100
}

// ============================================================
// Prediction & Analytics Types
// ============================================================

/**
 * ML Prediction result
 */
export interface Prediction {
  id: string
  futureId: string
  futureName: string
  predictionDate: string
  targetDate: string
  predictedRange: PredictionRange
  trend: TrendDirection
  factors: PredictionFactor[]
  accuracy?: number // Historical accuracy if available
  modelVersion: string
}

/**
 * Factor contributing to prediction
 */
export interface PredictionFactor {
  name: string
  impact: number // -100 to 100
  description: string
  category: 'WEATHER' | 'PRODUCTION' | 'DEMAND' | 'GEOPOLITICAL' | 'TECHNICAL' | 'SENTIMENT'
}

// ============================================================
// UI & Component Types
// ============================================================

/**
 * Filter options for futures
 */
export interface FilterOptions {
  commodityTypes: CommodityType[]
  regions: Region[]
  trends: TrendDirection[]
  volatilityRange: [number, number]
}

/**
 * Map marker data
 */
export interface MapMarker {
  id: string
  position: Coordinates
  future: FutureIndex
  icon: string
  color: string
}

/**
 * Dashboard statistics
 */
export interface DashboardStats {
  totalFutures: number
  mostVolatile: FutureIndex[]
  topGainers: FutureIndex[]
  topLosers: FutureIndex[]
  criticalWeatherAlerts: WeatherData[]
  highImpactNews: NewsItem[]
}

/**
 * API Response wrapper
 */
export interface ApiResponse<T> {
  success: boolean
  data: T
  message?: string
  timestamp: string
}

/**
 * Paginated response
 */
export interface PaginatedResponse<T> {
  content: T[]
  page: number
  size: number
  totalElements: number
  totalPages: number
}
