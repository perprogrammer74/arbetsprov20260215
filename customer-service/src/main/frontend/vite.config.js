import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { fileURLToPath, URL } from 'node:url'

// https://vitejs.dev/config/
export default defineConfig({

  plugins: [vue()],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    }
  },
  server: {
    port: 5173, // Default Vite port
    proxy: {
      // Directs any request starting with /api to your Spring Boot server
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        secure: false,
        // Optional: rewrite path if your backend doesn't expect /api
        // rewrite: (path) => path.replace(/^\/api/, '')
      }
    }
  },
  build: {
    // This sends the build straight to your Spring Boot folder
    outDir: '../../../src/main/resources/static',
    emptyOutDir: true, // Clears the old files so you don't have "ghost" JS files
  }
})