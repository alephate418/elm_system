import { fileURLToPath, URL } from 'node:url'

import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import vueDevTools from 'vite-plugin-vue-devtools'

import UnoCSS from 'unocss/vite'

import AutoImport from 'unplugin-auto-import/vite'
import Components from 'unplugin-vue-components/vite'
import { ElementPlusResolver } from 'unplugin-vue-components/resolvers'

// https://vite.dev/config/
export default defineConfig({
  plugins: [
    vue(),
    vueDevTools(),
    UnoCSS(),
    AutoImport({
      resolvers: [ElementPlusResolver()],
    }),
    Components({
      resolvers: [ElementPlusResolver()],
    }),
  ],
  assetsInclude: ['**/*.png', '**/*.jpg', '**/*.jpeg'],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    }
  },
  server: {
    port: 5173, // 前端运行端口（可自定义）
    open: true, // 启动后自动打开浏览器
    cors: true, // 允许跨域
    proxy: {
      // 配置接口代理：匹配以 /api 开头的请求
      '/api': {
        target: 'http://localhost:8080', // 后端接口的基础地址（替换为你的后端地址）
        changeOrigin: true, // 开启跨域代理（关键）
        // rewrite: (path) => path.replace(/^\/api/, '') // 可选：去掉请求路径中的 /api 前缀
        // 示例：前端请求 /api/user/login → 转发到 http://localhost:3000/user/login
      },
    }
  }
})
