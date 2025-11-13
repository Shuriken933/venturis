/**
 * Futures Store
 *
 * Manages the state of futures markets data, filters, and selections
 */

import { defineStore } from 'pinia'
import type {
  FutureIndex,
  FilterOptions,
  CommodityType,
  Region,
  TrendDirection
} from '~/types'

interface FuturesState {
  futures: FutureIndex[]
  selectedFuture: FutureIndex | null
  filters: FilterOptions
  loading: boolean
  error: string | null
  lastUpdated: string | null
}

export const useFuturesStore = defineStore('futures', {
  state: (): FuturesState => ({
    futures: [],
    selectedFuture: null,
    filters: {
      commodityTypes: [],
      regions: [],
      trends: [],
      volatilityRange: [0, 100]
    },
    loading: false,
    error: null,
    lastUpdated: null
  }),

  getters: {
    /**
     * Get filtered futures based on current filters
     */
    filteredFutures: (state): FutureIndex[] => {
      return state.futures.filter((future) => {
        // Filter by commodity type
        if (
          state.filters.commodityTypes.length > 0 &&
          !state.filters.commodityTypes.includes(future.commodityType)
        ) {
          return false
        }

        // Filter by region
        if (
          state.filters.regions.length > 0 &&
          !state.filters.regions.includes(future.region)
        ) {
          return false
        }

        // Filter by trend
        if (
          state.filters.trends.length > 0 &&
          !state.filters.trends.includes(future.trend)
        ) {
          return false
        }

        // Filter by volatility range
        const [minVol, maxVol] = state.filters.volatilityRange
        if (future.volatilityIndex < minVol || future.volatilityIndex > maxVol) {
          return false
        }

        return true
      })
    },

    /**
     * Get futures grouped by commodity type
     */
    futuresByCommodity: (state) => {
      return state.futures.reduce(
        (acc, future) => {
          if (!acc[future.commodityType]) {
            acc[future.commodityType] = []
          }
          acc[future.commodityType].push(future)
          return acc
        },
        {} as Record<CommodityType, FutureIndex[]>
      )
    },

    /**
     * Get top gainers (by change percent)
     */
    topGainers: (state): FutureIndex[] => {
      return [...state.futures]
        .sort((a, b) => b.changePercent - a.changePercent)
        .slice(0, 5)
    },

    /**
     * Get top losers (by change percent)
     */
    topLosers: (state): FutureIndex[] => {
      return [...state.futures]
        .sort((a, b) => a.changePercent - b.changePercent)
        .slice(0, 5)
    },

    /**
     * Get most volatile futures
     */
    mostVolatile: (state): FutureIndex[] => {
      return [...state.futures]
        .sort((a, b) => b.volatilityIndex - a.volatilityIndex)
        .slice(0, 5)
    }
  },

  actions: {
    /**
     * Fetch all futures from the API
     */
    async fetchFutures() {
      this.loading = true
      this.error = null

      try {
        const api = useApi()
        const response = await api.getFutures()
        this.futures = response.content
        this.lastUpdated = new Date().toISOString()
      } catch (err) {
        this.error = err instanceof Error ? err.message : 'Failed to fetch futures'
        console.error('Error fetching futures:', err)
      } finally {
        this.loading = false
      }
    },

    /**
     * Fetch a specific future by ID
     */
    async fetchFutureById(id: string) {
      this.loading = true
      this.error = null

      try {
        const api = useApi()
        const future = await api.getFutureById(id)
        this.selectedFuture = future

        // Update in the list if it exists
        const index = this.futures.findIndex((f) => f.id === id)
        if (index !== -1) {
          this.futures[index] = future
        }
      } catch (err) {
        this.error = err instanceof Error ? err.message : 'Failed to fetch future'
        console.error('Error fetching future:', err)
      } finally {
        this.loading = false
      }
    },

    /**
     * Set selected future
     */
    setSelectedFuture(future: FutureIndex | null) {
      this.selectedFuture = future
    },

    /**
     * Update filters
     */
    updateFilters(filters: Partial<FilterOptions>) {
      this.filters = {
        ...this.filters,
        ...filters
      }
    },

    /**
     * Reset filters to default
     */
    resetFilters() {
      this.filters = {
        commodityTypes: [],
        regions: [],
        trends: [],
        volatilityRange: [0, 100]
      }
    },

    /**
     * Toggle commodity type filter
     */
    toggleCommodityType(type: CommodityType) {
      const index = this.filters.commodityTypes.indexOf(type)
      if (index === -1) {
        this.filters.commodityTypes.push(type)
      } else {
        this.filters.commodityTypes.splice(index, 1)
      }
    },

    /**
     * Toggle region filter
     */
    toggleRegion(region: Region) {
      const index = this.filters.regions.indexOf(region)
      if (index === -1) {
        this.filters.regions.push(region)
      } else {
        this.filters.regions.splice(index, 1)
      }
    },

    /**
     * Toggle trend filter
     */
    toggleTrend(trend: TrendDirection) {
      const index = this.filters.trends.indexOf(trend)
      if (index === -1) {
        this.filters.trends.push(trend)
      } else {
        this.filters.trends.splice(index, 1)
      }
    }
  }
})
