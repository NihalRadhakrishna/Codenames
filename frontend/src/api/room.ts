import { api } from "./client"
import type { AxiosResponse } from "axios"
import type { Room } from "../types/room"

const ROOM_API_URL = '/room'



export const createRoom = (): Promise<AxiosResponse<Room>> => {
    return api.post<Room>(ROOM_API_URL);
}

export const joinRoom = (code: string): Promise<AxiosResponse<Room>> => {
    return api.post<Room>(`${ROOM_API_URL}/${code}/join`)
}

export const getRoom = (code: string): Promise<AxiosResponse<Room>> => {
    return api.get<Room>(`${ROOM_API_URL}/${code}`)
}