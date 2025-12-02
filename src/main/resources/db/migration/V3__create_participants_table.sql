CREATE TABLE IF NOT EXISTS participants (
	id BIGSERIAL PRIMARY KEY,
	chat_id BIGINT NOT NULL,
	user_id UUID NOT NULL,
	role VARCHAR(50) NOT NULL,
	joined_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
	
	CONSTRAINT uq_participants UNIQUE (chat_id, user_id)
	
	CONSTRAINT fk_participants_chat
		FOREIGN KEY (chat_id)
		REFERENCES chats(id)
		ON DELETE CASCADE
);