export type Role = 'SPYMASTER' | 'OPERATIVE' | 'SPECTATOR'
export type Team = 'RED' | 'BLUE'
export type RoomStatus = 'OPEN' | 'STARTING' | 'IN_GAME' | 'CLOSED'

export type RoomMember = {
    playerId: string;
    displayName: string;
    role: Role;
    team: Team | null;
}
export type Room = {
    code: string;
    hostPlayerId: string;
    members: RoomMember[];
    status: RoomStatus;
}