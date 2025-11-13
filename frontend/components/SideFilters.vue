<template>
  <aside class="h-full flex flex-col bg-navy-900 border-r border-navy-800 overflow-hidden">
    <!-- Header -->
    <div class="p-4 border-b border-navy-800">
      <div class="flex items-center justify-between mb-2">
        <h2 class="text-lg font-semibold text-navy-50">Filters</h2>
        <button
          @click="resetAllFilters"
          class="text-sm text-petroleum-400 hover:text-petroleum-300 transition-colors"
        >
          Reset
        </button>
      </div>
      <p class="text-sm text-navy-400">
        {{ filteredCount }} of {{ totalCount }} markets
      </p>
    </div>

    <!-- Filters Content -->
    <div class="flex-1 overflow-y-auto scrollbar-thin p-4 space-y-6">
      <!-- Commodity Type Filter -->
      <div class="filter-section">
        <h3 class="filter-title">Commodity Type</h3>
        <div class="space-y-2">
          <label
            v-for="type in commodityTypes"
            :key="type.value"
            class="filter-checkbox"
          >
            <input
              type="checkbox"
              :checked="filters.commodityTypes.includes(type.value)"
              @change="toggleCommodityType(type.value)"
              class="checkbox"
            />
            <span class="flex items-center space-x-2">
              <span :class="type.icon" class="text-lg"></span>
              <span>{{ type.label }}</span>
            </span>
            <span class="ml-auto text-navy-400 text-sm">
              {{ getCountByType(type.value) }}
            </span>
          </label>
        </div>
      </div>

      <!-- Region Filter -->
      <div class="filter-section">
        <h3 class="filter-title">Region</h3>
        <div class="space-y-2">
          <label
            v-for="region in regions"
            :key="region.value"
            class="filter-checkbox"
          >
            <input
              type="checkbox"
              :checked="filters.regions.includes(region.value)"
              @change="toggleRegion(region.value)"
              class="checkbox"
            />
            <span>{{ region.label }}</span>
            <span class="ml-auto text-navy-400 text-sm">
              {{ getCountByRegion(region.value) }}
            </span>
          </label>
        </div>
      </div>

      <!-- Trend Filter -->
      <div class="filter-section">
        <h3 class="filter-title">Market Trend</h3>
        <div class="space-y-2">
          <label
            v-for="trend in trends"
            :key="trend.value"
            class="filter-checkbox"
          >
            <input
              type="checkbox"
              :checked="filters.trends.includes(trend.value)"
              @change="toggleTrend(trend.value)"
              class="checkbox"
            />
            <span class="flex items-center space-x-2">
              <span
                class="w-2 h-2 rounded-full"
                :style="{ backgroundColor: trend.color }"
              ></span>
              <span>{{ trend.label }}</span>
            </span>
            <span class="ml-auto text-navy-400 text-sm">
              {{ getCountByTrend(trend.value) }}
            </span>
          </label>
        </div>
      </div>

      <!-- Volatility Range Filter -->
      <div class="filter-section">
        <h3 class="filter-title">Volatility Index</h3>
        <div class="space-y-3">
          <div class="flex justify-between text-sm">
            <span class="text-navy-400">Min: {{ filters.volatilityRange[0] }}</span>
            <span class="text-navy-400">Max: {{ filters.volatilityRange[1] }}</span>
          </div>
          <input
            type="range"
            :value="filters.volatilityRange[0]"
            @input="updateVolatilityMin($event)"
            min="0"
            max="100"
            class="range-slider"
          />
          <input
            type="range"
            :value="filters.volatilityRange[1]"
            @input="updateVolatilityMax($event)"
            min="0"
            max="100"
            class="range-slider"
          />
        </div>
      </div>

      <!-- Quick Filters -->
      <div class="filter-section">
        <h3 class="filter-title">Quick Filters</h3>
        <div class="flex flex-wrap gap-2">
          <button
            @click="applyQuickFilter('topGainers')"
            class="badge badge-success cursor-pointer hover:bg-petroleum-800 transition-colors"
          >
            Top Gainers
          </button>
          <button
            @click="applyQuickFilter('topLosers')"
            class="badge badge-danger cursor-pointer hover:bg-red-800 transition-colors"
          >
            Top Losers
          </button>
          <button
            @click="applyQuickFilter('mostVolatile')"
            class="badge badge-warning cursor-pointer hover:bg-golden-800 transition-colors"
          >
            Most Volatile
          </button>
        </div>
      </div>
    </div>
  </aside>
</template>

<script setup lang="ts">
/**
 * SideFilters Component
 *
 * Left sidebar with filtering options for futures markets
 */

import { CommodityType, Region, TrendDirection } from '~/types'
import { useFuturesStore } from '~/stores/futures'

// Store
const futuresStore = useFuturesStore()

// Computed
const filters = computed(() => futuresStore.filters)
const allFutures = computed(() => futuresStore.futures)
const filteredFutures = computed(() => futuresStore.filteredFutures)
const filteredCount = computed(() => filteredFutures.value.length)
const totalCount = computed(() => allFutures.value.length)

// Filter options
const commodityTypes = [
  { value: CommodityType.AGRICULTURAL, label: 'Agricultural', icon: '🌾' },
  { value: CommodityType.ENERGY, label: 'Energy', icon: '⚡' },
  { value: CommodityType.METALS, label: 'Metals', icon: '⚙️' },
  { value: CommodityType.LIVESTOCK, label: 'Livestock', icon: '🐄' },
  { value: CommodityType.FINANCIAL, label: 'Financial', icon: '💰' }
]

const regions = [
  { value: Region.NORTH_AMERICA, label: 'North America' },
  { value: Region.SOUTH_AMERICA, label: 'South America' },
  { value: Region.EUROPE, label: 'Europe' },
  { value: Region.ASIA, label: 'Asia' },
  { value: Region.AFRICA, label: 'Africa' },
  { value: Region.MIDDLE_EAST, label: 'Middle East' },
  { value: Region.OCEANIA, label: 'Oceania' }
]

const trends = [
  { value: TrendDirection.BULLISH, label: 'Bullish', color: '#40b27d' },
  { value: TrendDirection.BEARISH, label: 'Bearish', color: '#ef4444' },
  { value: TrendDirection.VOLATILE, label: 'Volatile', color: '#f7c91f' },
  { value: TrendDirection.NEUTRAL, label: 'Neutral', color: '#4080b0' }
]

/**
 * Get count of futures by commodity type
 */
const getCountByType = (type: CommodityType): number => {
  return allFutures.value.filter(f => f.commodityType === type).length
}

/**
 * Get count of futures by region
 */
const getCountByRegion = (region: Region): number => {
  return allFutures.value.filter(f => f.region === region).length
}

/**
 * Get count of futures by trend
 */
const getCountByTrend = (trend: TrendDirection): number => {
  return allFutures.value.filter(f => f.trend === trend).length
}

/**
 * Toggle commodity type filter
 */
const toggleCommodityType = (type: CommodityType) => {
  futuresStore.toggleCommodityType(type)
}

/**
 * Toggle region filter
 */
const toggleRegion = (region: Region) => {
  futuresStore.toggleRegion(region)
}

/**
 * Toggle trend filter
 */
const toggleTrend = (trend: TrendDirection) => {
  futuresStore.toggleTrend(trend)
}

/**
 * Update volatility min value
 */
const updateVolatilityMin = (event: Event) => {
  const value = parseInt((event.target as HTMLInputElement).value)
  futuresStore.updateFilters({
    volatilityRange: [value, filters.value.volatilityRange[1]]
  })
}

/**
 * Update volatility max value
 */
const updateVolatilityMax = (event: Event) => {
  const value = parseInt((event.target as HTMLInputElement).value)
  futuresStore.updateFilters({
    volatilityRange: [filters.value.volatilityRange[0], value]
  })
}

/**
 * Reset all filters
 */
const resetAllFilters = () => {
  futuresStore.resetFilters()
}

/**
 * Apply quick filter presets
 */
const applyQuickFilter = (type: 'topGainers' | 'topLosers' | 'mostVolatile') => {
  resetAllFilters()
  // Quick filters are handled by getters in the store
  // This is just a visual feedback
}
</script>

<style scoped>
.filter-section {
  @apply space-y-3;
}

.filter-title {
  @apply text-sm font-semibold text-navy-300 uppercase tracking-wide mb-2;
}

.filter-checkbox {
  @apply flex items-center space-x-3 p-2 rounded-lg hover:bg-navy-800 cursor-pointer transition-colors;
}

.checkbox {
  @apply w-4 h-4 rounded border-2 border-navy-600 bg-navy-900 checked:bg-petroleum-600 checked:border-petroleum-600 focus:ring-2 focus:ring-petroleum-500 cursor-pointer;
}

.range-slider {
  @apply w-full h-2 bg-navy-800 rounded-lg appearance-none cursor-pointer;
}

.range-slider::-webkit-slider-thumb {
  @apply appearance-none w-4 h-4 bg-petroleum-500 rounded-full cursor-pointer hover:bg-petroleum-400;
}

.range-slider::-moz-range-thumb {
  @apply w-4 h-4 bg-petroleum-500 rounded-full cursor-pointer hover:bg-petroleum-400 border-none;
}
</style>
