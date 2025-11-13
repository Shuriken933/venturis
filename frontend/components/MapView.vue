<template>
  <div class="map-container" ref="mapContainer">
    <div id="venturis-map" class="w-full h-full"></div>

    <!-- Map Controls -->
    <div class="absolute top-4 right-4 z-[1000] space-y-2">
      <button
        @click="resetView"
        class="btn-secondary shadow-lg"
        title="Reset View"
      >
        <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15" />
        </svg>
      </button>
    </div>

    <!-- Loading Overlay -->
    <div v-if="loading" class="absolute inset-0 bg-navy-950/80 backdrop-blur-sm flex items-center justify-center z-[1001]">
      <div class="text-center">
        <div class="loading-spinner mx-auto mb-4"></div>
        <p class="text-navy-300">Loading market data...</p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
/**
 * MapView Component
 *
 * Interactive world map displaying futures markets with geographic markers
 * Uses Leaflet for map rendering and interaction
 */

import type { FutureIndex, MapMarker, TrendDirection } from '~/types'
import { useFuturesStore } from '~/stores/futures'

// Props
const props = defineProps<{
  height?: string
}>()

// State
const mapContainer = ref<HTMLElement | null>(null)
const map = ref<any>(null)
const markers = ref<any[]>([])
const loading = ref(true)

// Store
const futuresStore = useFuturesStore()

// Computed
const futures = computed(() => futuresStore.filteredFutures)

// Emit events
const emit = defineEmits<{
  markerClick: [future: FutureIndex]
}>()

/**
 * Initialize the Leaflet map
 */
const initMap = () => {
  if (typeof window === 'undefined' || !window.L) {
    return
  }

  const L = window.L

  // Create map instance
  map.value = L.map('venturis-map', {
    center: [20, 0],
    zoom: 2,
    minZoom: 2,
    maxZoom: 10,
    zoomControl: true,
    attributionControl: false
  })

  // Add tile layer with dark theme
  L.tileLayer('https://{s}.basemaps.cartocdn.com/dark_all/{z}/{x}/{y}{r}.png', {
    maxZoom: 19,
    subdomains: 'abcd'
  }).addTo(map.value)

  // Add custom attribution
  L.control.attribution({
    position: 'bottomright',
    prefix: false
  }).addAttribution('© OpenStreetMap contributors').addTo(map.value)

  loading.value = false
}

/**
 * Get marker color based on trend
 */
const getMarkerColor = (trend: TrendDirection): string => {
  switch (trend) {
    case 'BULLISH':
      return '#40b27d' // petroleum green
    case 'BEARISH':
      return '#ef4444' // red
    case 'VOLATILE':
      return '#f7c91f' // golden
    default:
      return '#4080b0' // navy blue
  }
}

/**
 * Get marker icon HTML
 */
const getMarkerIcon = (future: FutureIndex) => {
  const color = getMarkerColor(future.trend)
  const size = 32

  return window.L.divIcon({
    className: 'custom-marker',
    html: `
      <div class="relative">
        <div class="absolute -inset-2 rounded-full animate-ping opacity-20" style="background-color: ${color};"></div>
        <div class="relative w-8 h-8 rounded-full border-2 flex items-center justify-center cursor-pointer transition-transform hover:scale-110"
             style="background-color: ${color}; border-color: rgba(255,255,255,0.3);">
          <svg class="w-5 h-5 text-white" fill="currentColor" viewBox="0 0 20 20">
            <path d="M10 18a8 8 0 100-16 8 8 0 000 16zm1-11a1 1 0 10-2 0v3.586L7.707 9.293a1 1 0 00-1.414 1.414l3 3a1 1 0 001.414 0l3-3a1 1 0 00-1.414-1.414L11 10.586V7z"/>
          </svg>
        </div>
      </div>
    `,
    iconSize: [size, size],
    iconAnchor: [size / 2, size / 2]
  })
}

/**
 * Create marker popup content
 */
const createPopupContent = (future: FutureIndex): string => {
  const changeColor = future.changePercent >= 0 ? '#40b27d' : '#ef4444'
  const changeIcon = future.changePercent >= 0 ? '↑' : '↓'

  return `
    <div class="p-2 min-w-[200px]">
      <div class="font-semibold text-lg mb-1">${future.name}</div>
      <div class="text-sm text-navy-300 mb-2">${future.symbol}</div>
      <div class="space-y-1">
        <div class="flex justify-between">
          <span class="text-navy-400">Price:</span>
          <span class="font-medium">$${future.currentPrice.toFixed(2)}</span>
        </div>
        <div class="flex justify-between">
          <span class="text-navy-400">Change:</span>
          <span class="font-medium" style="color: ${changeColor};">
            ${changeIcon} ${Math.abs(future.changePercent).toFixed(2)}%
          </span>
        </div>
        <div class="flex justify-between">
          <span class="text-navy-400">Volatility:</span>
          <span class="font-medium">${future.volatilityIndex.toFixed(1)}</span>
        </div>
      </div>
      <button class="btn-primary w-full mt-3 text-sm py-1" onclick="window.dispatchEvent(new CustomEvent('future-click', { detail: '${future.id}' }))">
        View Details
      </button>
    </div>
  `
}

/**
 * Add markers to the map
 */
const addMarkers = () => {
  if (!map.value || !window.L) return

  // Clear existing markers
  markers.value.forEach(marker => marker.remove())
  markers.value = []

  // Add new markers
  futures.value.forEach((future) => {
    const marker = window.L.marker(
      [future.coordinates.latitude, future.coordinates.longitude],
      { icon: getMarkerIcon(future) }
    ).addTo(map.value)

    marker.bindPopup(createPopupContent(future), {
      className: 'venturis-popup'
    })

    marker.on('click', () => {
      emit('markerClick', future)
    })

    markers.value.push(marker)
  })
}

/**
 * Reset map view to initial position
 */
const resetView = () => {
  if (map.value) {
    map.value.setView([20, 0], 2)
  }
}

/**
 * Handle future detail click from popup
 */
const handleFutureClick = (event: any) => {
  const futureId = event.detail
  const future = futures.value.find(f => f.id === futureId)
  if (future) {
    emit('markerClick', future)
  }
}

// Lifecycle hooks
onMounted(() => {
  // Initialize map after a short delay to ensure DOM is ready
  setTimeout(() => {
    initMap()
    addMarkers()
  }, 100)

  // Listen for future click events from popup
  window.addEventListener('future-click', handleFutureClick)
})

onUnmounted(() => {
  // Clean up
  if (map.value) {
    map.value.remove()
  }
  window.removeEventListener('future-click', handleFutureClick)
})

// Watch for futures changes
watch(futures, () => {
  addMarkers()
}, { deep: true })
</script>

<style scoped>
.map-container {
  position: relative;
  width: 100%;
  height: v-bind(height || '100%');
}

#venturis-map {
  background: #050f16;
}

/* Custom marker styles */
:deep(.custom-marker) {
  background: transparent;
  border: none;
}

/* Popup styles */
:deep(.venturis-popup .leaflet-popup-content-wrapper) {
  background: #0f2a42;
  color: #f0f4f8;
  border: 1px solid #1a4d7a;
  border-radius: 8px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.5);
}

:deep(.venturis-popup .leaflet-popup-tip) {
  background: #0f2a42;
}
</style>
