import '@unocss/reset/tailwind.css'
import 'virtual:uno.css'
import './assets/main.css'
import { createApp } from 'vue';
import { createPinia } from 'pinia' // 导入Pinia
import App from './view/App.vue';
import router from './router/index.js';
import ElementPlus from 'element-plus';
import 'element-plus/dist/index.css';
const pinia = createPinia()
const app = createApp(App);

app.use(pinia)
app.use(router);
app.mount('#app');
app.use(ElementPlus);
