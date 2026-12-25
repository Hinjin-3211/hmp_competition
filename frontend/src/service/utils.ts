import axios from "axios"

const backend_url = "http://localhost:8080/api"

export type Result<T> = {
    code: number,
    message: string,
    result: T
}
export const request = async <T = any>(url: string, data?: any): Promise<Result<T>> => {
    const res = await axios.post<Result<T>>(backend_url + url, data)
    console.log(res.data)
    return res.data
}