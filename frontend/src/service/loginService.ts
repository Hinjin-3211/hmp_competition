import { request, type Result } from "./utils"

const url = "/login"

export const login = async (name: string, password: string): Promise<Result<LoginVO>> => {
    const data: LoginDTO = {
        name: name, password: password
    }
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