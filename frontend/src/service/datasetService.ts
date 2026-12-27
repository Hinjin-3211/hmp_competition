import { request } from "../utils/api"

const url = "/dataset"

export const getDatasets = async () => {
    const res = await request(url + "/getDatasets", "")
    console.log(res.message)
}