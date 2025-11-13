<template>
  <aside class="h-full flex flex-col bg-navy-900 border-l border-navy-800 overflow-hidden">
    <!-- Header -->
    <div class="p-4 border-b border-navy-800">
      <div class="flex items-center justify-between mb-2">
        <h2 class="text-lg font-semibold text-navy-50 flex items-center space-x-2">
          <span class="status-dot status-online"></span>
          <span>Live News</span>
        </h2>
        <button
          @click="refreshNews"
          :disabled="loading"
          class="text-petroleum-400 hover:text-petroleum-300 transition-colors"
          title="Refresh"
        >
          <svg
            class="w-5 h-5"
            :class="{ 'animate-spin': loading }"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15" />
          </svg>
        </button>
      </div>
      <p class="text-sm text-navy-400">
        Latest updates from global markets
      </p>
    </div>

    <!-- News Items -->
    <div class="flex-1 overflow-y-auto scrollbar-thin">
      <!-- Loading State -->
      <div v-if="loading && news.length === 0" class="p-4">
        <div v-for="i in 3" :key="i" class="animate-pulse mb-4">
          <div class="h-4 bg-navy-800 rounded w-3/4 mb-2"></div>
          <div class="h-3 bg-navy-800 rounded w-full mb-1"></div>
          <div class="h-3 bg-navy-800 rounded w-2/3"></div>
        </div>
      </div>

      <!-- News Cards -->
      <div v-else-if="news.length > 0" class="space-y-2 p-2">
        <article
          v-for="item in news"
          :key="item.id"
          class="news-card"
          @click="selectNewsItem(item)"
        >
          <!-- Image -->
          <div v-if="item.imageUrl" class="news-image">
            <img :src="item.imageUrl" :alt="item.title" class="w-full h-full object-cover" />
            <div class="absolute top-2 right-2">
              <span
                class="badge text-xs px-2 py-1"
                :class="getSentimentBadgeClass(item.sentiment)"
              >
                {{ getSentimentLabel(item.sentiment) }}
              </span>
            </div>
          </div>

          <!-- Content -->
          <div class="p-3 space-y-2">
            <h3 class="text-sm font-semibold text-navy-50 line-clamp-2 hover:text-petroleum-400 transition-colors">
              {{ item.title }}
            </h3>

            <p class="text-xs text-navy-400 line-clamp-2">
              {{ item.summary }}
            </p>

            <!-- Meta Info -->
            <div class="flex items-center justify-between text-xs text-navy-500">
              <div class="flex items-center space-x-2">
                <span>{{ item.source }}</span>
                <span>•</span>
                <span>{{ formatTime(item.publishedAt) }}</span>
              </div>
              <div class="flex items-center space-x-1">
                <svg class="w-3 h-3" fill="currentColor" viewBox="0 0 20 20">
                  <path d="M10 12a2 2 0 100-4 2 2 0 000 4z"/>
                  <path fill-rule="evenodd" d="M.458 10C1.732 5.943 5.522 3 10 3s8.268 2.943 9.542 7c-1.274 4.057-5.064 7-9.542 7S1.732 14.057.458 10zM14 10a4 4 0 11-8 0 4 4 0 018 0z" clip-rule="evenodd"/>
                </svg>
                <span>{{ item.impactScore }}</span>
              </div>
            </div>

            <!-- Correlated Futures -->
            <div v-if="item.correlatedFutures.length > 0" class="flex flex-wrap gap-1">
              <span
                v-for="futureId in item.correlatedFutures.slice(0, 3)"
                :key="futureId"
                class="badge badge-info text-xs px-2 py-0.5"
              >
                {{ getFutureName(futureId) }}
              </span>
              <span
                v-if="item.correlatedFutures.length > 3"
                class="badge badge-info text-xs px-2 py-0.5"
              >
                +{{ item.correlatedFutures.length - 3 }}
              </span>
            </div>
          </div>
        </article>
      </div>

      <!-- Empty State -->
      <div v-else class="p-8 text-center text-navy-400">
        <svg class="w-12 h-12 mx-auto mb-4 opacity-50" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 20H5a2 2 0 01-2-2V6a2 2 0 012-2h10a2 2 0 012 2v1m2 13a2 2 0 01-2-2V7m2 13a2 2 0 002-2V9a2 2 0 00-2-2h-2m-4-3H9M7 16h6M7 8h6v4H7V8z" />
        </svg>
        <p>No news available</p>
      </div>
    </div>
  </aside>
</template>

<script setup lang="ts">
/**
 * NewsFeed Component
 *
 * Right sidebar displaying live news feed with sentiment analysis
 */

import type { NewsItem, Sentiment } from '~/types'
import { useFuturesStore } from '~/stores/futures'

// State
const news = ref<NewsItem[]>([])
const loading = ref(false)
const selectedNews = ref<NewsItem | null>(null)

// Store
const futuresStore = useFuturesStore()

// Emit events
const emit = defineEmits<{
  newsClick: [news: NewsItem]
}>()

/**
 * Fetch news from API
 */
const fetchNews = async () => {
  loading.value = true
  try {
    const api = useApi()
    const response = await api.getNews({ size: 20 })
    news.value = response.content
  } catch (error) {
    console.error('Error fetching news:', error)
  } finally {
    loading.value = false
  }
}

/**
 * Refresh news feed
 */
const refreshNews = () => {
  fetchNews()
}

/**
 * Select a news item
 */
const selectNewsItem = (item: NewsItem) => {
  selectedNews.value = item
  emit('newsClick', item)
}

/**
 * Get sentiment badge class
 */
const getSentimentBadgeClass = (sentiment: Sentiment): string => {
  switch (sentiment) {
    case 'VERY_POSITIVE':
    case 'POSITIVE':
      return 'badge-success'
    case 'NEGATIVE':
    case 'VERY_NEGATIVE':
      return 'badge-danger'
    default:
      return 'badge-info'
  }
}

/**
 * Get sentiment label
 */
const getSentimentLabel = (sentiment: Sentiment): string => {
  switch (sentiment) {
    case 'VERY_POSITIVE':
      return '↑↑'
    case 'POSITIVE':
      return '↑'
    case 'NEGATIVE':
      return '↓'
    case 'VERY_NEGATIVE':
      return '↓↓'
    default:
      return '→'
  }
}

/**
 * Format timestamp
 */
const formatTime = (timestamp: string): string => {
  const date = new Date(timestamp)
  const now = new Date()
  const diffInMinutes = Math.floor((now.getTime() - date.getTime()) / 60000)

  if (diffInMinutes < 1) return 'Just now'
  if (diffInMinutes < 60) return `${diffInMinutes}m ago`
  if (diffInMinutes < 1440) return `${Math.floor(diffInMinutes / 60)}h ago`
  return `${Math.floor(diffInMinutes / 1440)}d ago`
}

/**
 * Get future name by ID
 */
const getFutureName = (futureId: string): string => {
  const future = futuresStore.futures.find(f => f.id === futureId)
  return future?.symbol || futureId
}

// Lifecycle hooks
onMounted(() => {
  fetchNews()

  // Set up auto-refresh every 5 minutes
  const interval = setInterval(fetchNews, 5 * 60 * 1000)
  onUnmounted(() => clearInterval(interval))
})
</script>

<style scoped>
.news-card {
  @apply bg-navy-800 rounded-lg overflow-hidden cursor-pointer transition-all duration-200 hover:shadow-lg hover:shadow-petroleum-500/10 hover:border-petroleum-600 border border-transparent;
}

.news-image {
  @apply relative h-32 overflow-hidden;
}

.news-image::after {
  content: '';
  @apply absolute inset-0 bg-gradient-to-t from-navy-900 to-transparent;
}

.line-clamp-2 {
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
</style>
