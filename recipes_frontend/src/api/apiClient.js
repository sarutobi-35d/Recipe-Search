import axios from "axios";
import { toApiError } from "./apiError";

const apiClient = axios.create({
    baseURL: import.meta.env.VITE_API_BASE_URL,
    timeout: 10000,
});


export async function request({method, url, params, data}) {

    try {
        const response = await apiClient.request({method, url, params, data});
        return response.data;

    } catch (error) {
        throw toApiError(error);
    }
}


export function get(url, params){
    return request({method: "get", url, params});
}