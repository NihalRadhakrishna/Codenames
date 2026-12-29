import { api } from "./client"
import type { AxiosResponse } from "axios"
import type { Session } from "../types/session"

const SESSION_API_URL = '/session';



export const getCurrentSession = (): Promise<AxiosResponse<Session>> => {
    return api.get<Session>(SESSION_API_URL);
}

export const createOrUpdateSession = (displayName: string): Promise<AxiosResponse<Session>> => {
    return api.post<Session>(SESSION_API_URL, { displayName });
}

export const deleteSession = (): Promise<AxiosResponse<void>> => {
    return api.delete<void>(SESSION_API_URL);
}
