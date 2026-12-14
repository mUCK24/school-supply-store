import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// The backend is reached through the API gateway on port 8080.
// The proxy forwards every /api request to it, so the browser sees one origin (no CORS needed).
const gateway = { '/api': { target: 'http://localhost:8080', changeOrigin: true } }

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  base: '/school_supply_store/',
  server: {
    port: 5173,
    proxy: gateway,
    watch: {
      usePolling: true,
    },
  },
  preview: {
    proxy: gateway,
  },
})
