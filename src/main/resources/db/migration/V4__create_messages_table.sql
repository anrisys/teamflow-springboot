CREATE TABLE IF NOT EXISTS messages (
	id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
	chat_id UUID NOT NULL,
	sender_id UUID NOT NULL,
	recipient_ID UUID,
	content VARCHAR(1000) NOT NULL,
	status VARCHAR(25) NOT NULL,
	created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
	
	CONSTRAINT fk_messages_chat
		FOREIGN KEY (chat_id)
		REFERENCES chats(public_id)
		ON DELETE CASCADE
);

CREATE INDEX idx_messages_chat_id_created_at
ON messages(chat_id, created_at DESC);