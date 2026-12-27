CREATE TABLE rooms (
    id UUID PRIMARY KEY,
    code VARCHAR(6) NOT NULL UNIQUE,
    host_player_id UUID NOT NULL,
    status VARCHAR(20) NOT NULL,
    version BIGINT NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,

    CONSTRAINT ck_rooms_code CHECK (code ~ '^[A-Z0-9]{6}$'),
    CONSTRAINT ck_rooms_status CHECK (status IN ('OPEN', 'STARTING', 'IN_GAME', 'CLOSED'))
);

CREATE TABLE room_members (
    player_id UUID PRIMARY KEY,
    room_id UUID NOT NULL REFERENCES rooms (id) ON DELETE CASCADE,
    display_name VARCHAR(30) NOT NULL,
    role VARCHAR(20) NOT NULL,
    team VARCHAR(10),
    joined_at TIMESTAMPTZ NOT NULL,
    last_seen_at TIMESTAMPTZ NOT NULL,

    CONSTRAINT ck_room_members_seat CHECK (
        (role = 'SPECTATOR' AND team IS NULL)
        OR (role IN ('SPYMASTER', 'OPERATIVE') AND team IS NOT NULL AND team IN ('RED', 'BLUE'))
    )
);

CREATE INDEX idx_room_members_room ON room_members (room_id);
CREATE INDEX idx_room_members_last_seen ON room_members (last_seen_at);

CREATE UNIQUE INDEX uk_room_team_spymaster
    ON room_members (room_id, team) WHERE role = 'SPYMASTER';
