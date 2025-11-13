<template>
  <div class="relative h-[calc(100vh-4rem)] flex">
    <!-- Left Sidebar - Filters -->
    <div class="w-80 flex-shrink-0 hidden lg:block">
      <SideFilters />
    </div>

    <!-- Main Content - Map -->
    <div class="flex-1 relative">
      <MapView
        height="100%"
        @marker-click="handleMarkerClick"
      />

      <!-- Mobile Filter Toggle -->
      <button
        @click="showMobileFilters = !showMobileFilters"
        class="lg:hidden absolute top-4 left-4 z-[1000] btn-primary shadow-lg"
      >
        <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 4a1 1 0 011-1h16a1 1 0 011 1v2.586a1 1 0 01-.293.707l-6.414 6.414a1 1 0 00-.293.707V17l-4 4v-6.586a1 1 0 00-.293-.707L3.293 7.293A1 1 0 013 6.586V4z" />
        </svg>
      </button>

      <!-- Floating Stats Card -->
      <div class="absolute bottom-4 left-4 z-[1000] glass rounded-lg p-4 max-w-md hidden xl:block">
        <h3 class="text-sm font-semibold text-navy-300 mb-3">Market Overview</h3>
        <div class="grid grid-cols-3 gap-4">
          <div>
            <div class="text-xs text-navy-400 mb-1">Total Markets</div>
            <div class="text-xl font-bold text-navy-50">{{ futuresStore.futures.length }}</div>
          </div>
          <div>
            <div class="text-xs text-navy-400 mb-1">Filtered</div>
            <div class="text-xl font-bold text-petroleum-400">{{ futuresStore.filteredFutures.length }}</div>
          </div>
          <div>
            <div class="text-xs text-navy-400 mb-1">Active</div>
            <div class="text-xl font-bold text-golden-400 flex items-center">
              <span class="status-dot status-online mr-2"></span>
              {{ futuresStore.futures.length }}
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Right Sidebar - News Feed -->
    <div class="w-96 flex-shrink-0 hidden xl:block">
      <NewsFeed @news-click="handleNewsClick" />
    </div>

    <!-- Mobile News Toggle -->
    <button
      @click="showMobileNews = !showMobileNews"
      class="xl:hidden fixed bottom-4 right-4 z-[1000] btn-primary shadow-lg rounded-full w-14 h-14 flex items-center justify-center"
    >
      <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 20H5a2 2 0 01-2-2V6a2 2 0 012-2h10a2 2 0 012 2v1m2 13a2 2 0 01-2-2V7m2 13a2 2 0 002-2V9a2 2 0 00-2-2h-2m-4-3H9M7 16h6M7 8h6v4H7V8z" />
      </svg>
      <span v-if="unreadNewsCount > 0" class="absolute -top-1 -right-1 w-5 h-5 bg-red-500 rounded-full flex items-center justify-center text-xs font-bold">
        {{ unreadNewsCount }}
      </span>
    </button>

    <!-- Chart Panel -->
    <ChartPanel
      :future="selectedFuture"
      :is-open="showChartPanel"
      @close="closeChartPanel"
    />

    <!-- Mobile Filters Overlay -->
    <Teleport to="body">
      <Transition name="slide-left">
        <div
          v-if="showMobileFilters"
          class="lg:hidden fixed inset-0 z-50 flex"
          @click.self="showMobileFilters = false"
        >
          <div class="w-80 h-full bg-navy-900 shadow-2xl">
            <div class="flex items-center justify-between p-4 border-b border-navy-800">
              <h2 class="text-lg font-semibold">Filters</h2>
              <button @click="showMobileFilters = false" class="text-navy-400 hover:text-navy-200">
                <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
                </svg>
              </button>
            </div>
            <SideFilters />
          </div>
          <div class="flex-1 bg-black/50 backdrop-blur-sm" @click="showMobileFilters = false"></div>
        </div>
      </Transition>
    </Teleport>

    <!-- Mobile News Overlay -->
    <Teleport to="body">
      <Transition name="slide-right">
        <div
          v-if="showMobileNews"
          class="xl:hidden fixed inset-0 z-50 flex"
          @click.self="showMobileNews = false"
        >
          <div class="flex-1 bg-black/50 backdrop-blur-sm" @click="showMobileNews = false"></div>
          <div class="w-96 h-full bg-navy-900 shadow-2xl">
            <div class="flex items-center justify-between p-4 border-b border-navy-800">
              <h2 class="text-lg font-semibold">News Feed</h2>
              <button @click="showMobileNews = false" class="text-navy-400 hover:text-navy-200">
                <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
                </svg>
              </button>
            </div>
            <NewsFeed @news-click="handleNewsClick" />
          </div>
        </div>
      </Transition>
    </Teleport>
  </div>
</template>

<script setup lang="ts">
/**
 * Index Page
 *
 * Main application page with map, filters, and news feed
 */

import type { FutureIndex, NewsItem } from '~/types'
import { useFuturesStore } from '~/stores/futures'

// Page metadata
definePageMeta({
  layout: 'default'
})

useHead({
  title: 'Market Intelligence'
})

// Store
const futuresStore = useFuturesStore()

// State
const selectedFuture = ref<FutureIndex | null>(null)
const showChartPanel = ref(false)
const showMobileFilters = ref(false)
const showMobileNews = ref(false)
const unreadNewsCount = ref(0)

/**
 * Handle marker click on map
 */
const handleMarkerClick = (future: FutureIndex) => {
  selectedFuture.value = future
  showChartPanel.value = true
  futuresStore.setSelectedFuture(future)
}

/**
 * Handle news item click
 */
const handleNewsClick = (news: NewsItem) => {
  // If the news is correlated to a future, select it
  if (news.correlatedFutures.length > 0) {
    const futureId = news.correlatedFutures[0]
    const future = futuresStore.futures.find(f => f.id === futureId)
    if (future) {
      handleMarkerClick(future)
    }
  }
  showMobileNews.value = false
}

/**
 * Close chart panel
 */
const closeChartPanel = () => {
  showChartPanel.value = false
  selectedFuture.value = null
  futuresStore.setSelectedFuture(null)
}

// Lifecycle hooks
onMounted(async () => {
  // Fetch initial data
  await futuresStore.fetchFutures()
})

// Keyboard shortcuts
onMounted(() => {
  const handleKeydown = (e: KeyboardEvent) => {
    // ESC to close panel
    if (e.key === 'Escape') {
      if (showChartPanel.value) {
        closeChartPanel()
      } else if (showMobileFilters.value) {
        showMobileFilters.value = false
      } else if (showMobileNews.value) {
        showMobileNews.value = false
      }
    }
  }

  window.addEventListener('keydown', handleKeydown)
  onUnmounted(() => window.removeEventListener('keydown', handleKeydown))
})
</script>

<style scoped>
/* Transition animations */
.slide-left-enter-active,
.slide-left-leave-active {
  transition: all 0.3s ease;
}

.slide-left-enter-from {
  transform: translateX(-100%);
  opacity: 0;
}

.slide-left-leave-to {
  transform: translateX(-100%);
  opacity: 0;
}

.slide-right-enter-active,
.slide-right-leave-active {
  transition: all 0.3s ease;
}

.slide-right-enter-from {
  transform: translateX(100%);
  opacity: 0;
}

.slide-right-leave-to {
  transform: translateX(100%);
  opacity: 0;
}
</style>
