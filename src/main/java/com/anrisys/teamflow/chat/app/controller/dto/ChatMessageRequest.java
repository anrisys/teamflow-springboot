package com.anrisys.teamflow.chat.app.controller.dto;

import java.util.UUID;

public class ChatMessageRequest {
    private UUID chatId;          // Target chat (optional for new chats)
    private UUID recipientId;     // For personal chats
    private String content;       // Message content
    private MessageType type;     // TEXT, IMAGE, FILE, etc.
    private String metadata;      // Additional data (file URL, image dimensions, etc.)
    
    public enum MessageType {
        TEXT,
        IMAGE,
        FILE,
        SYSTEM  // For system messages like "user joined"
    }
    
    // Constructors
    public ChatMessageRequest() {}
    
    public ChatMessageRequest(UUID chatId, UUID recipientId, String content, MessageType type) {
        this.chatId = chatId;
        this.recipientId = recipientId;
        this.content = content;
        this.type = type;
    }
    
    // Factory methods
    public static ChatMessageRequest textMessage(UUID chatId, UUID recipientId, String content) {
        return new ChatMessageRequest(chatId, recipientId, content, MessageType.TEXT);
    }
    
    public static ChatMessageRequest personalMessage(UUID recipientId, String content) {
        return new ChatMessageRequest(null, recipientId, content, MessageType.TEXT);
    }
    
    // Getters and Setters
    public UUID getChatId() { return chatId; }
    public void setChatId(UUID chatId) { this.chatId = chatId; }
    
    public UUID getRecipientId() { return recipientId; }
    public void setRecipientId(UUID recipientId) { this.recipientId = recipientId; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public MessageType getType() { return type; }
    public void setType(MessageType type) { this.type = type; }
    
    public String getMetadata() { return metadata; }
    public void setMetadata(String metadata) { this.metadata = metadata; }
    
    // Validation
    public boolean isValid() {
        return content != null && !content.trim().isEmpty() 
            && (chatId != null || recipientId != null);
    }
    
    @Override
    public String toString() {
        return "ChatMessageRequest{" +
                "chatId=" + chatId +
                ", recipientId=" + recipientId +
                ", content='" + (content != null ? content.substring(0, Math.min(content.length(), 50)) + "..." : "null") +
                ", type=" + type +
                '}';
    }
}