<script setup>
import { ref, onMounted, onUnmounted } from 'vue'

const library = ref(null)
const error = ref('')
const loading = ref(true)

let timer = null

// Get library sensor readings from the backend
async function loadReadings() {
  try {
    const response = await fetch('/api/sensor-readings/latest/1')

    if (!response.ok) {
      throw new Error('Could not load sensor data')
    }

    library.value = await response.json()

    error.value = ''
  } catch {
    error.value = 'Unable to refresh sensor data'
  } finally {
    loading.value = false
  }
}

// Format sensor values
function formatValue(value) {
  if (value === null || value === undefined) {
    return 'N/A'
  }

  return Number(value).toFixed(2)
}

// Format reading time
function formatTime(timestamp) {
  return new Date(timestamp).toLocaleString()
}

// Load data when the page opens
onMounted(() => {
  loadReadings()

  timer = setInterval(loadReadings, 5000)
})

// Stop refreshing when the page closes
onUnmounted(() => {
  clearInterval(timer)
})
</script>

<template>
  <header class="header">
    <h1>Smart Sound Monitoring</h1>
    <p>Smart Campus Environmental Monitoring System</p>
  </header>

  <main class="container">
    <h2>Library Overview</h2>
    <p class="subtitle">Latest environmental readings</p>

    <p v-if="loading">Loading sensor data...</p>

    <p v-if="error" class="error">
      {{ error }}
    </p>

    <section v-if="library" class="room-card">
      <h2>{{ library.roomName }}</h2>

      <div class="sensors">
        <div class="sensor">
          <p>Temperature</p>
          <h3>{{ formatValue(library.temperature) }} °C</h3>
        </div>

        <div class="sensor">
          <p>Humidity</p>
          <h3>{{ formatValue(library.humidity) }} %</h3>
        </div>

        <div class="sensor">
          <p>Noise Level</p>
          <h3>{{ formatValue(library.noiseRms) }} RMS</h3>
        </div>

        <div class="sensor">
          <p>Light Level</p>
          <h3>{{ formatValue(library.lightRaw) }} Raw</h3>
        </div>
      </div>

      <p class="timestamp">
        Last reading: {{ formatTime(library.timestamp) }}
      </p>
    </section>

    <p class="refresh-info">
      Data refreshes automatically every 5 seconds.
    </p>
  </main>
</template>