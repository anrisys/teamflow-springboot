CREATE TABLE IF NOT EXISTS chats (
	id BIGSERIAL PRIMARY KEY,
	public_id UUID NOT NULL,
	created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
	type VARCHAR(25) NOT NULL,
	last_message_preview VARCHAR(100) NOT NULL,
	last_message_timestamp TIMESTAMPTZ NOT NULL,
	name VARCHAR(255),
	
	CONSTRAINT uq_chats_public_id UNIQUE (public_id)
);