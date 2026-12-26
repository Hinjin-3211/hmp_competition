import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
    history: createWebHistory(),
    routes: [
        { path: '/', redirect: '/login' },
        { path: '/login', name: 'login', component: () => import("../views/login/LoginView.vue") },
        { path: '/register', name: 'register', component: () => import("../views/login/RegisterView.vue") },
        {
            path: '/main', name: "main",
            component: () => import("../layout/index.vue"),
            children: [
                { path: "/home", name: "home", component: () => import("../views/home/HomeView.vue") },
                { path: "/dataset", name: "dataset", component: () => import("../views/dataset/Dataset.vue") }
            ]
        }
    ]
})

export default router