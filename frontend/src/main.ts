import { createApp } from 'vue'
import { createPinia } from 'pinia'
import TDesign from 'tdesign-vue-next';
import App from './App.vue'
import router from './router/index.ts';
import 'tdesign-vue-next/es/style/index.css';

const app = createApp(App)
app.use(createPinia()).use(TDesign).use(router)
app.config.warnHandler = (msg, instance, trace) => {
    // TDesign有bug，忽略这个警告
    if (msg.includes('Slot "default" invoked outside of the render function')) {
        return;
    }
    console.warn(msg, trace);
};
app.mount('#app')
