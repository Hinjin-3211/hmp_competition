import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
    history: createWebHistory(),
    routes: [
        { path: '/', redirect: '/login' },
        { path: '/login', name: 'login', component: () => import("../views/login/LoginView.vue") },
        { path: '/home', name: "home", component: () => import("../views/home/HomeView.vue") }
    ]
})

export default router