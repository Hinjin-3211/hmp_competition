import vue from '@vitejs/plugin-vue'
import { defineConfig } from 'vite'

// https://vite.dev/config/
export default defineConfig({
  devtools: {
    // Remove this `apply` property to enable devtools for build as well
    apply: 'serve',
  },
  plugins: [vue()],
  server: {
    forwardConsole: {
      unhandledErrors: true,
      logLevels: ['log', 'warn', 'error', 'info', 'debug']  // 把所有级别都加上
    }
  }
})
