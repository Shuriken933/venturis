/**
 * API Composable
 *
 * Provides methods to interact with the Venturis backend API
 */

import type {
  FutureIndex,
  ChartData,
  WeatherData,
  NewsItem,
  Prediction,
  DashboardStats,
  ApiResponse,
  PaginatedResponse
} from '~/types'

/**
 * Custom composable for API calls
 */
export const useApi = () => {
  const config = useRuntimeConfig()
  const apiBase = config.public.apiBase

  /**
   * Generic fetch wrapper with error handling
   */
  const apiFetch = async <T>(
    endpoint: string,
    options: any = {}
  ): Promise<T> => {
    try {
      const response = await $fetch<ApiResponse<T>>(`${apiBase}${endpoint}`, {
        ...options,
        headers: {
          'Content-Type': 'application/json',
          ...options.headers
        }
      })

      if (!response.success) {
        throw new Error(response.message || 'API request failed')
      }

      return response.data
    } catch (error) {
      console.error('API Error:', error)
      throw error
    }
  }

  // ============================================================
  // Futures API Methods
  // ============================================================

  /**
   * Get all futures with optional filters
   */
  const getFutures = async (filters?: {
    commodityType?: string
    region?: string
    page?: number
    size?: number
  }): Promise<PaginatedResponse<FutureIndex>> => {
    const params = new URLSearchParams()
    if (filters?.commodityType) params.append('commodityType', filters.commodityType)
    if (filters?.region) params.append('region', filters.region)
    if (filters?.page !== undefined) params.append('page', filters.page.toString())
    if (filters?.size !== undefined) params.append('size', filters.size.toString())

    const query = params.toString()
    return apiFetch<PaginatedResponse<FutureIndex>>(
      `/futures${query ? `?${query}` : ''}`
    )
  }

  /**
   * Get detailed information for a specific future
   */
  const getFutureById = async (id: string): Promise<FutureIndex> => {
    return apiFetch<FutureIndex>(`/futures/${id}`)
  }

  /**
   * Get chart data for a specific future
   */
  const getFutureChart = async (
    id: string,
    timeframe: string = '1M'
  ): Promise<ChartData> => {
    return apiFetch<ChartData>(`/futures/${id}/chart?timeframe=${timeframe}`)
  }

  // ============================================================
  // Weather API Methods
  // ============================================================

  /**
   * Get current weather data for all zones
   */
  const getWeather = async (): Promise<WeatherData[]> => {
    return apiFetch<WeatherData[]>('/weather')
  }

  /**
   * Get weather data for a specific zone
   */
  const getWeatherByZone = async (zoneId: string): Promise<WeatherData> => {
    return apiFetch<WeatherData>(`/weather/zones/${zoneId}`)
  }

  // ============================================================
  // News API Methods
  // ============================================================

  /**
   * Get latest news with optional filters
   */
  const getNews = async (filters?: {
    category?: string
    sentiment?: string
    page?: number
    size?: number
  }): Promise<PaginatedResponse<NewsItem>> => {
    const params = new URLSearchParams()
    if (filters?.category) params.append('category', filters.category)
    if (filters?.sentiment) params.append('sentiment', filters.sentiment)
    if (filters?.page !== undefined) params.append('page', filters.page.toString())
    if (filters?.size !== undefined) params.append('size', filters.size.toString())

    const query = params.toString()
    return apiFetch<PaginatedResponse<NewsItem>>(
      `/news${query ? `?${query}` : ''}`
    )
  }

  /**
   * Get detailed news article
   */
  const getNewsById = async (id: string): Promise<NewsItem> => {
    return apiFetch<NewsItem>(`/news/${id}`)
  }

  /**
   * Get news correlated to a specific future
   */
  const getNewsByFuture = async (futureId: string): Promise<NewsItem[]> => {
    return apiFetch<NewsItem[]>(`/news/correlations/${futureId}`)
  }

  // ============================================================
  // Prediction API Methods
  // ============================================================

  /**
   * Get all predictions
   */
  const getPredictions = async (): Promise<Prediction[]> => {
    return apiFetch<Prediction[]>('/predictions')
  }

  /**
   * Get prediction for a specific future
   */
  const getPredictionByFuture = async (futureId: string): Promise<Prediction> => {
    return apiFetch<Prediction>(`/predictions/${futureId}`)
  }

  // ============================================================
  // Dashboard API Methods
  // ============================================================

  /**
   * Get dashboard statistics
   */
  const getDashboardStats = async (): Promise<DashboardStats> => {
    return apiFetch<DashboardStats>('/dashboard/stats')
  }

  return {
    // Futures
    getFutures,
    getFutureById,
    getFutureChart,
    // Weather
    getWeather,
    getWeatherByZone,
    // News
    getNews,
    getNewsById,
    getNewsByFuture,
    // Predictions
    getPredictions,
    getPredictionByFuture,
    // Dashboard
    getDashboardStats
  }
}
