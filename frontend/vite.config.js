import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import WindiCSS from 'vite-plugin-windicss'

export default defineConfig({
  plugins: [
    vue(),
    WindiCSS(),
  ],
  server: {
    port: 3561,
    proxy: {
      '/api': {
        target: 'http://backend:8561',
        changeOrigin: true,
      }
    }
  }
})
