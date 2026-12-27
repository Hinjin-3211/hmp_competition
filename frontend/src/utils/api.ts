import axios from "axios"
import { useUserStore } from "../stores/user"
import { useRouter } from "vue-router"

const base_url = "http://localhost:8080/api"
const router = useRouter()
export type Result<T> = {
    code: number,
    message: string,
    result: T
}

const service = axios.create({
    baseURL: base_url,
    timeout: 5000
})

export const request = async <T = any>(url: string, data?: any): Promise<Result<T>> => {
    const res = await service.post<Result<T>>(base_url + url, data)
    console.log(res.data)
    return res.data
}

service.interceptors.request.use(config => {
    const userStore = useUserStore()

    const token = userStore.getToken
    if (token) {
        config.headers.Authorization = 'Bearer ' + token
    }
    return config
})
service.interceptors.response.use(
    res => res,
    err => {
        if (err.response?.status === 401) {
            const userStore = useUserStore()
            userStore.logoutUpdate()
            router.push({ name: "login" })
        }
        return Promise.reject(err)
    }
)
export default service