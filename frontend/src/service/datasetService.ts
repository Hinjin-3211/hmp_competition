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
    return {
        code: 200,
        message: "success",
        result: {
            id: id,
            name: "hinjin",
            createTime: "2026-12-30T17:23:50",
            updateTime: "2026-12-30T17:23:50",
            status: "PRIVATE",
            operactor: "hinjin3211",
            operactorId: 100003,
            isTrainDatasetExist: false,
            isTestDatasetExist: false,
            readmePath: "",
            isPipelineExist: false,
        }
    }
}
export type DatasetDetail = {
    id: number,
    name: string,
    createTime: string,
    updateTime: string,
    status: DatasetStatus,
    operactor: string,
    operactorId: number,
    isTrainDatasetExist: boolean,
    isTestDatasetExist: boolean,
    readmePath: string,
    isPipelineExist: boolean,
}