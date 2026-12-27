import { createApp } from 'vue'
import { createPinia } from 'pinia'
import TDesign from 'tdesign-vue-next';
import App from './App.vue'
import router from './router/index.ts';
import 'tdesign-vue-next/es/style/index.css';

const app = createApp(App)
app.use(createPinia()).use(TDesign).use(router)
app.mount('#app')
