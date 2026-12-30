import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '../stores/user.ts'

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
                { path: "/dataset", name: "dataset", component: () => import("../views/dataset/DatasetView.vue") },
                { path: "/dataset/:datasetId", name: "datasetDetail", component: () => import("../views/dataset/DatasetDetail.vue") },
                { path: "/test", name: "test", component: () => import("../views/Test.vue") },

            ]
        }
    ]
})

router.beforeEach((to, _, next) => {
    const token = useUserStore().getToken
    if (to.path !== '/login' && to.path !== '/register' && !token) {
        next('/login')
    } else {
        next()
    }
})

export default router