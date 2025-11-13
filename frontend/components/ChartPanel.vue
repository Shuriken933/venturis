<template>
  <div class="chart-panel" :class="{ 'panel-open': isOpen }">
    <!-- Close Button -->
    <button
      v-if="isOpen"
      @click="close"
      class="absolute top-4 right-4 z-10 text-navy-400 hover:text-navy-200 transition-colors"
    >
      <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
      </svg>
    </button>

    <!-- Content -->
    <div v-if="future" class="p-6 space-y-6 h-full overflow-y-auto scrollbar-thin">
      <!-- Header -->
      <div class="space-y-2">
        <div class="flex items-start justify-between">
          <div>
            <h2 class="text-2xl font-bold text-navy-50">{{ future.name }}</h2>
            <p class="text-navy-400">{{ future.symbol }}</p>
          </div>
          <span
            class="badge text-sm px-3 py-1"
            :class="getTrendBadgeClass(future.trend)"
          >
            {{ future.trend }}
          </span>
        </div>

        <!-- Current Price -->
        <div class="flex items-end space-x-4">
          <div class="text-4xl font-bold text-navy-50">
            ${{ future.currentPrice.toFixed(2) }}
          </div>
          <div
            class="text-xl font-semibold mb-1"
            :class="future.changePercent >= 0 ? 'text-petroleum-400' : 'text-red-400'"
          >
            {{ future.changePercent >= 0 ? '↑' : '↓' }}
            {{ Math.abs(future.changePercent).toFixed(2) }}%
          </div>
        </div>

        <!-- Key Metrics -->
        <div class="grid grid-cols-3 gap-4 pt-4">
          <div class="metric-card">
            <div class="text-xs text-navy-400 mb-1">Volume</div>
            <div class="text-lg font-semibold text-navy-50">
              {{ formatNumber(future.volume) }}
            </div>
          </div>
          <div class="metric-card">
            <div class="text-xs text-navy-400 mb-1">Open Interest</div>
            <div class="text-lg font-semibold text-navy-50">
              {{ formatNumber(future.openInterest) }}
            </div>
          </div>
          <div class="metric-card">
            <div class="text-xs text-navy-400 mb-1">Volatility</div>
            <div class="text-lg font-semibold text-navy-50">
              {{ future.volatilityIndex.toFixed(1) }}
            </div>
          </div>
        </div>
      </div>

      <!-- Timeframe Selector -->
      <div class="flex items-center space-x-2 border-b border-navy-800 pb-4">
        <button
          v-for="tf in timeframes"
          :key="tf.value"
          @click="selectedTimeframe = tf.value"
          class="px-3 py-1 rounded text-sm font-medium transition-colors"
          :class="selectedTimeframe === tf.value
            ? 'bg-petroleum-600 text-white'
            : 'bg-navy-800 text-navy-300 hover:bg-navy-700'"
        >
          {{ tf.label }}
        </button>
      </div>

      <!-- Chart -->
      <div class="chart-container">
        <div v-if="chartLoading" class="flex items-center justify-center h-64">
          <div class="loading-spinner"></div>
        </div>
        <div v-else-if="chartData" class="h-64">
          <!-- Placeholder for actual chart implementation -->
          <div class="w-full h-full bg-navy-950 rounded-lg flex items-center justify-center border border-navy-800">
            <div class="text-center text-navy-400">
              <svg class="w-16 h-16 mx-auto mb-2 opacity-50" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 12l3-3 3 3 4-4M8 21l4-4 4 4M3 4h18M4 4h16v12a1 1 0 01-1 1H5a1 1 0 01-1-1V4z" />
              </svg>
              <p class="text-sm">Chart visualization (ECharts integration)</p>
              <p class="text-xs mt-1">Data points: {{ chartData.data.length }}</p>
            </div>
          </div>
        </div>
      </div>

      <!-- Prediction Section -->
      <div v-if="prediction" class="prediction-section">
        <h3 class="text-lg font-semibold text-navy-50 mb-4">Price Prediction</h3>

        <!-- Prediction Range -->
        <div class="bg-navy-950 rounded-lg p-4 space-y-3">
          <div class="flex items-center justify-between">
            <span class="text-sm text-navy-400">Predicted Range</span>
            <span class="badge badge-info text-xs">
              {{ future.predictedRange.confidence }}% confidence
            </span>
          </div>

          <div class="space-y-2">
            <div class="flex items-center justify-between">
              <span class="text-sm text-navy-300">High</span>
              <span class="text-lg font-semibold text-petroleum-400">
                ${{ future.predictedRange.high.toFixed(2) }}
              </span>
            </div>
            <div class="flex items-center justify-between">
              <span class="text-sm text-navy-300">Mid</span>
              <span class="text-lg font-semibold text-navy-50">
                ${{ future.predictedRange.mid.toFixed(2) }}
              </span>
            </div>
            <div class="flex items-center justify-between">
              <span class="text-sm text-navy-300">Low</span>
              <span class="text-lg font-semibold text-red-400">
                ${{ future.predictedRange.low.toFixed(2) }}
              </span>
            </div>
          </div>

          <!-- Visual Range Bar -->
          <div class="relative h-8 bg-navy-900 rounded-full overflow-hidden mt-4">
            <div
              class="absolute inset-y-0 bg-gradient-to-r from-red-500 via-golden-500 to-petroleum-500 opacity-50"
              :style="{
                left: '0%',
                right: '0%'
              }"
            ></div>
            <div
              class="absolute top-1/2 transform -translate-y-1/2 w-1 h-full bg-white"
              :style="{
                left: `${getPricePosition(future.currentPrice)}%`
              }"
            ></div>
          </div>
        </div>

        <!-- Prediction Factors -->
        <div v-if="prediction.factors && prediction.factors.length > 0" class="mt-4 space-y-2">
          <h4 class="text-sm font-semibold text-navy-300 mb-2">Key Factors</h4>
          <div
            v-for="factor in prediction.factors.slice(0, 5)"
            :key="factor.name"
            class="flex items-center space-x-3 p-2 bg-navy-950 rounded"
          >
            <div
              class="flex-shrink-0 w-2 h-2 rounded-full"
              :class="factor.impact > 0 ? 'bg-petroleum-500' : 'bg-red-500'"
            ></div>
            <div class="flex-1 min-w-0">
              <div class="text-sm text-navy-200">{{ factor.name }}</div>
              <div class="text-xs text-navy-400 truncate">{{ factor.description }}</div>
            </div>
            <div
              class="text-sm font-medium"
              :class="factor.impact > 0 ? 'text-petroleum-400' : 'text-red-400'"
            >
              {{ factor.impact > 0 ? '+' : '' }}{{ factor.impact }}
            </div>
          </div>
        </div>
      </div>

      <!-- Related News -->
      <div v-if="relatedNews.length > 0" class="related-news">
        <h3 class="text-lg font-semibold text-navy-50 mb-4">Related News</h3>
        <div class="space-y-2">
          <a
            v-for="newsItem in relatedNews.slice(0, 5)"
            :key="newsItem.id"
            :href="newsItem.url"
            target="_blank"
            rel="noopener noreferrer"
            class="block p-3 bg-navy-950 rounded-lg hover:bg-navy-800 transition-colors"
          >
            <div class="flex items-start justify-between space-x-3">
              <div class="flex-1 min-w-0">
                <h4 class="text-sm font-medium text-navy-200 line-clamp-2 mb-1">
                  {{ newsItem.title }}
                </h4>
                <div class="flex items-center space-x-2 text-xs text-navy-400">
                  <span>{{ newsItem.source }}</span>
                  <span>•</span>
                  <span>{{ formatTime(newsItem.publishedAt) }}</span>
                </div>
              </div>
              <span
                class="badge text-xs"
                :class="getSentimentBadgeClass(newsItem.sentiment)"
              >
                {{ getSentimentLabel(newsItem.sentiment) }}
              </span>
            </div>
          </a>
        </div>
      </div>
    </div>

    <!-- Empty State -->
    <div v-else class="h-full flex items-center justify-center text-navy-400">
      <div class="text-center">
        <svg class="w-16 h-16 mx-auto mb-4 opacity-50" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z" />
        </svg>
        <p>Select a market to view details</p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
/**
 * ChartPanel Component
 *
 * Displays detailed chart, prediction, and related news for a selected future
 */

import type { FutureIndex, ChartData, Prediction, NewsItem, Sentiment, TrendDirection } from '~/types'

// Props
const props = defineProps<{
  future: FutureIndex | null
  isOpen: boolean
}>()

// Emit
const emit = defineEmits<{
  close: []
}>()

// State
const chartData = ref<ChartData | null>(null)
const prediction = ref<Prediction | null>(null)
const relatedNews = ref<NewsItem[]>([])
const chartLoading = ref(false)
const selectedTimeframe = ref('1M')

// Timeframe options
const timeframes = [
  { value: '1D', label: '1D' },
  { value: '1W', label: '1W' },
  { value: '1M', label: '1M' },
  { value: '3M', label: '3M' },
  { value: '1Y', label: '1Y' },
  { value: 'ALL', label: 'All' }
]

/**
 * Fetch chart data
 */
const fetchChartData = async () => {
  if (!props.future) return

  chartLoading.value = true
  try {
    const api = useApi()
    chartData.value = await api.getFutureChart(props.future.id, selectedTimeframe.value)
  } catch (error) {
    console.error('Error fetching chart data:', error)
  } finally {
    chartLoading.value = false
  }
}

/**
 * Fetch prediction data
 */
const fetchPrediction = async () => {
  if (!props.future) return

  try {
    const api = useApi()
    prediction.value = await api.getPredictionByFuture(props.future.id)
  } catch (error) {
    console.error('Error fetching prediction:', error)
  }
}

/**
 * Fetch related news
 */
const fetchRelatedNews = async () => {
  if (!props.future) return

  try {
    const api = useApi()
    relatedNews.value = await api.getNewsByFuture(props.future.id)
  } catch (error) {
    console.error('Error fetching related news:', error)
  }
}

/**
 * Close panel
 */
const close = () => {
  emit('close')
}

/**
 * Get trend badge class
 */
const getTrendBadgeClass = (trend: TrendDirection): string => {
  switch (trend) {
    case 'BULLISH':
      return 'badge-success'
    case 'BEARISH':
      return 'badge-danger'
    case 'VOLATILE':
      return 'badge-warning'
    default:
      return 'badge-info'
  }
}

/**
 * Get sentiment badge class
 */
const getSentimentBadgeClass = (sentiment: Sentiment): string => {
  if (sentiment === 'VERY_POSITIVE' || sentiment === 'POSITIVE') return 'badge-success'
  if (sentiment === 'NEGATIVE' || sentiment === 'VERY_NEGATIVE') return 'badge-danger'
  return 'badge-info'
}

/**
 * Get sentiment label
 */
const getSentimentLabel = (sentiment: Sentiment): string => {
  switch (sentiment) {
    case 'VERY_POSITIVE': return '↑↑'
    case 'POSITIVE': return '↑'
    case 'NEGATIVE': return '↓'
    case 'VERY_NEGATIVE': return '↓↓'
    default: return '→'
  }
}

/**
 * Format number with K/M/B suffixes
 */
const formatNumber = (num: number): string => {
  if (num >= 1e9) return (num / 1e9).toFixed(1) + 'B'
  if (num >= 1e6) return (num / 1e6).toFixed(1) + 'M'
  if (num >= 1e3) return (num / 1e3).toFixed(1) + 'K'
  return num.toString()
}

/**
 * Format time
 */
const formatTime = (timestamp: string): string => {
  const date = new Date(timestamp)
  const now = new Date()
  const diffInMinutes = Math.floor((now.getTime() - date.getTime()) / 60000)

  if (diffInMinutes < 60) return `${diffInMinutes}m ago`
  if (diffInMinutes < 1440) return `${Math.floor(diffInMinutes / 60)}h ago`
  return `${Math.floor(diffInMinutes / 1440)}d ago`
}

/**
 * Get price position percentage for range bar
 */
const getPricePosition = (currentPrice: number): number => {
  if (!props.future) return 50
  const { low, high } = props.future.predictedRange
  const range = high - low
  if (range === 0) return 50
  return ((currentPrice - low) / range) * 100
}

// Watch for future changes
watch(() => props.future, (newFuture) => {
  if (newFuture) {
    fetchChartData()
    fetchPrediction()
    fetchRelatedNews()
  }
}, { immediate: true })

// Watch for timeframe changes
watch(selectedTimeframe, () => {
  fetchChartData()
})
</script>

<style scoped>
.chart-panel {
  @apply fixed inset-y-0 right-0 w-0 bg-navy-900 border-l border-navy-800 transition-all duration-300 overflow-hidden z-40;
}

.panel-open {
  @apply w-full md:w-[600px] lg:w-[700px];
}

.metric-card {
  @apply bg-navy-950 rounded-lg p-3 border border-navy-800;
}

.prediction-section,
.related-news {
  @apply border-t border-navy-800 pt-6;
}

.line-clamp-2 {
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
</style>
