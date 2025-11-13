<template>
  <div class="min-h-screen flex flex-col">
    <!-- Top Navigation Bar -->
    <nav class="bg-navy-900 border-b border-navy-800 sticky top-0 z-50 backdrop-blur-md bg-opacity-95">
      <div class="container mx-auto px-4">
        <div class="flex items-center justify-between h-16">
          <!-- Logo -->
          <div class="flex items-center space-x-4">
            <NuxtLink to="/" class="flex items-center space-x-2 hover:opacity-80 transition-opacity">
              <div class="w-8 h-8 bg-gradient-to-br from-petroleum-500 to-golden-500 rounded-lg flex items-center justify-center">
                <span class="text-white font-bold text-lg">V</span>
              </div>
              <span class="text-xl font-bold text-gradient">Venturis</span>
            </NuxtLink>
          </div>

          <!-- Search Bar -->
          <div class="flex-1 max-w-xl mx-8">
            <div class="relative">
              <input
                type="text"
                placeholder="Search commodities or regions..."
                class="input-field w-full pl-10"
              />
              <div class="absolute left-3 top-1/2 transform -translate-y-1/2 text-navy-400">
                <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
                </svg>
              </div>
            </div>
          </div>

          <!-- Right Actions -->
          <div class="flex items-center space-x-4">
            <NuxtLink to="/dashboard" class="btn-outline">
              Dashboard
            </NuxtLink>
            <div class="flex items-center space-x-2">
              <span class="status-dot status-online"></span>
              <span class="text-sm text-navy-300">Live</span>
            </div>
          </div>
        </div>
      </div>
    </nav>

    <!-- Main Content -->
    <main class="flex-1">
      <slot />
    </main>

    <!-- Footer (optional) -->
    <footer class="bg-navy-900 border-t border-navy-800 py-4">
      <div class="container mx-auto px-4 text-center text-navy-400 text-sm">
        <p>Venturis © 2024 | Predictive Intelligence for Global Futures Markets</p>
      </div>
    </footer>
  </div>
</template>

<script setup lang="ts">
/**
 * Default Layout
 *
 * Main layout with navigation bar and footer
 */
</script>
