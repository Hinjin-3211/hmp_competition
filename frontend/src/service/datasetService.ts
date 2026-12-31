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
    status: DatasetStatus,
};

export type DatasetStatus = "PUBLIC" | "PRIVATE"

export const addDataset = async (name: String): Promise<Result<String>> => {
    const res = await request(url + "/addDataset" + "?name=" + name, "")
    return res
}
export const getDatasetDetail = async (id: number): Promise<Result<DatasetDetail>> => {
    const res = await request(url + "/datasetDetail" + "?id=" + id, "")
    return res
}
export type DatasetDetail = {
    id: number,
    name: string,
    createTime: string,
    updateTime: string,
    status: DatasetStatus,
    operactor: string,
    operactorId: number,
    isTrainDatasetExist: number,
    isTestDatasetExist: number,
    isReadmeExist: number,
    isPipelineExist: number,
}

export const getReadme = async (id: number): Promise<string> => {
    const res = await request(url + "/getReadme" + "?id=" + id, "")
    return res.result
}