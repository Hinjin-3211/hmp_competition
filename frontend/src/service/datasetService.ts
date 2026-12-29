import { request, type Result } from "../utils/api"

const url = "/dataset"

export const getDatasets = async (): Promise<Result<Dataset[]>> => {
    const res = await request(url + "/getDatasets", "")
    return res
}
export type Dataset = {
    id: number,
    name: string,
    createTime: string,
    updateTime: string,
    operator: string,
    status: string,
};