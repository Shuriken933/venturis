<template>
  <div id="app" class="min-h-screen bg-navy-950">
    <NuxtLayout>
      <NuxtPage />
    </NuxtLayout>
  </div>
</template>

<script setup lang="ts">
/**
 * Main App Component
 *
 * Root component of the Venturis application
 */

// Set page metadata
useHead({
  titleTemplate: '%s | Venturis',
  meta: [
    { name: 'description', content: 'Predictive intelligence for global futures markets' }
  ]
})

// Initialize color mode (dark theme)
const colorMode = useColorMode()
colorMode.preference = 'dark'
</script>

<style>
/* Additional global styles can be added here if needed */
</style>
