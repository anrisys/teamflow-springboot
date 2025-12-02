package com.anrisys.teamflow.chat.app.controller.dto;

import java.time.Instant;
import java.util.UUID;

import com.anrisys.teamflow.chat.domain.event.MessageSentEvent;

public class ChatMessageResponse {
    private UUID messageId;        // Server-generated message ID
    private UUID chatId;           // Chat identifier
    private UUID senderId;         // Who sent the message
    private String senderName;     // Display name (could be cached)
    private String content;        // Message content
    private ChatMessageRequest.MessageType type;
    private Instant timestamp;     // When it was sent
    private MessageStatus status;  // SENT, DELIVERED, READ
    private String metadata;
    
    public enum MessageStatus {
        SENT,
        DELIVERED, 
        READ,
        FAILED
    }
    
    // Constructors
    public ChatMessageResponse() {}
    
    public ChatMessageResponse(UUID messageId, UUID chatId, UUID senderId, 
                              String content, ChatMessageRequest.MessageType type, 
                              Instant timestamp) {
        this.messageId = messageId;
        this.chatId = chatId;
        this.senderId = senderId;
        this.content = content;
        this.type = type;
        this.timestamp = timestamp;
        this.status = MessageStatus.SENT;
    }
    
    // Factory methods
    public static ChatMessageResponse success(UUID messageId, UUID chatId, UUID senderId,
                                             String content, Instant timestamp) {
        return new ChatMessageResponse(messageId, chatId, senderId, content, 
                                     ChatMessageRequest.MessageType.TEXT, timestamp);
    }
    
    public static ChatMessageResponse error(String errorMessage) {
        ChatMessageResponse response = new ChatMessageResponse();
        response.content = errorMessage;
        response.type = ChatMessageRequest.MessageType.SYSTEM;
        response.status = MessageStatus.FAILED;
        response.timestamp = Instant.now();
        return response;
    }
    
    public static ChatMessageResponse fromEvent(MessageSentEvent event, String senderName) {
        ChatMessageResponse response = new ChatMessageResponse();
        response.messageId = event.getMessageId().value();
        response.chatId = event.getChatId().getValue();
        response.senderId = event.getSenderId().value();
        response.senderName = senderName;
        response.content = event.getContent();
        response.timestamp = event.getTimestamp();
        response.status = MessageStatus.SENT;
        response.type = ChatMessageRequest.MessageType.TEXT;
        return response;
    }
    
    // Getters and Setters
    public UUID getMessageId() { return messageId; }
    public void setMessageId(UUID messageId) { this.messageId = messageId; }
    
    public UUID getChatId() { return chatId; }
    public void setChatId(UUID chatId) { this.chatId = chatId; }
    
    public UUID getSenderId() { return senderId; }
    public void setSenderId(UUID senderId) { this.senderId = senderId; }
    
    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public ChatMessageRequest.MessageType getType() { return type; }
    public void setType(ChatMessageRequest.MessageType type) { this.type = type; }
    
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
    
    public MessageStatus getStatus() { return status; }
    public void setStatus(MessageStatus status) { this.status = status; }
    
    public String getMetadata() { return metadata; }
    public void setMetadata(String metadata) { this.metadata = metadata; }
    
    @Override
    public String toString() {
        return "ChatMessageResponse{" +
                "messageId=" + messageId +
                ", chatId=" + chatId +
                ", senderId=" + senderId +
                ", content='" + (content != null ? content.substring(0, Math.min(content.length(), 50)) + "..." : "null") +
                ", type=" + type +
                ", timestamp=" + timestamp +
                ", status=" + status +
                '}';
    }
}