import { request, type Result } from "./utils"

const url = "/login"

export const login = async (data: LoginDTO): Promise<Result<LoginVO>> => {
    const res = await request(url + "/login", data);
    return res;
}
export type LoginDTO = {
    name: string,
    password: string,
}
export type LoginVO = {
    token: string,
    avatar: string
}

export const register = async (data: RegisterDTO) => {
    const res = await request(url + "/register", data)
    console.log(res)

}
export type RegisterDTO = {
    name: String, password: String, phone: String, email: String
}