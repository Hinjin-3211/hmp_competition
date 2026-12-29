import { useUserStore } from "../stores/user";
import { request, type Result } from "../utils/api"

const url = "/login"


export const login = async (data: LoginDTO): Promise<Result<LoginVO>> => {
    const res = await request(url + "/login", data);
    if (res.code === 200) {
        const userStore = useUserStore()
        userStore.loginUpdate(res.result);
    }
    return res;
}
export type LoginDTO = {
    name: string,
    password: string,
}
export type LoginVO = {
    name: string,
    id: number,
    authority: Authority,
    token: string,
    avatar: string,
}
export type Authority = "SUPER_ADMIN" | "ADMIN" | "USER"

export const register = async (data: RegisterDTO): Promise<Result<string>> => {
    const res = await request(url + "/register", data)
    return res

}
export type RegisterDTO = {
    name: String, password: String, phone: String, email: String
}