package com.anrisys.teamflow.chat.app.controller.dto;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public class WebSocketEvent {
    private String eventType;      // Type of event
    private String message;        // Human-readable message
    private EventStatus status;    // SUCCESS, ERROR, WARNING
    private Instant timestamp;
    private String correlationId;  // For tracking request-response
    private Map<String, Object> data; // Additional event data
    
    public enum EventStatus {
        SUCCESS,
        ERROR,
        WARNING,
        INFO
    }
    
    // Common event types
    public static class EventTypes {
        public static final String MESSAGE_SENT = "MESSAGE_SENT";
        public static final String MESSAGE_DELIVERED = "MESSAGE_DELIVERED";
        public static final String MESSAGE_READ = "MESSAGE_READ";
        public static final String USER_JOINED = "USER_JOINED";
        public static final String USER_LEFT = "USER_LEFT";
        public static final String TYPING_START = "TYPING_START";
        public static final String TYPING_STOP = "TYPING_STOP";
        public static final String CHAT_CREATED = "CHAT_CREATED";
        public static final String ERROR = "ERROR";
        public static final String ACKNOWLEDGMENT = "ACKNOWLEDGMENT";
    }
    
    // Constructors
    public WebSocketEvent() {
        this.timestamp = Instant.now();
    }
    
    public WebSocketEvent(String eventType, String message) {
        this();
        this.eventType = eventType;
        this.message = message;
        this.status = EventStatus.INFO;
    }
    
    public WebSocketEvent(String eventType, String message, EventStatus status) {
        this();
        this.eventType = eventType;
        this.message = message;
        this.status = status;
    }
    
    // Factory methods
    public static WebSocketEvent success(String eventType, String message) {
        return new WebSocketEvent(eventType, message, EventStatus.SUCCESS);
    }
    
    public static WebSocketEvent error(String message) {
        return new WebSocketEvent(EventTypes.ERROR, message, EventStatus.ERROR);
    }
    
    public static WebSocketEvent acknowledgment(String correlationId, String message) {
        WebSocketEvent event = new WebSocketEvent(EventTypes.ACKNOWLEDGMENT, message, EventStatus.SUCCESS);
        event.setCorrelationId(correlationId);
        return event;
    }
    
    public static WebSocketEvent userJoined(UUID userId, String username) {
        WebSocketEvent event = new WebSocketEvent(EventTypes.USER_JOINED, 
            username + " joined the chat", EventStatus.INFO);
        event.addData("userId", userId);
        event.addData("username", username);
        return event;
    }
    
    public static WebSocketEvent typing(UUID userId, String username, boolean isTyping) {
        String eventType = isTyping ? EventTypes.TYPING_START : EventTypes.TYPING_STOP;
        WebSocketEvent event = new WebSocketEvent(eventType, 
            isTyping ? username + " is typing..." : "", EventStatus.INFO);
        event.addData("userId", userId);
        event.addData("username", username);
        event.addData("isTyping", isTyping);
        return event;
    }
    
    // Helper methods
    public WebSocketEvent addData(String key, Object value) {
        if (this.data == null) {
            this.data = new java.util.HashMap<>();
        }
        this.data.put(key, value);
        return this;
    }
    
    public Object getData(String key) {
        return data != null ? data.get(key) : null;
    }
    
    // Getters and Setters
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public EventStatus getStatus() { return status; }
    public void setStatus(EventStatus status) { this.status = status; }
    
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
    
    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }
    
    public Map<String, Object> getData() { return data; }
    public void setData(Map<String, Object> data) { this.data = data; }
    
    @Override
    public String toString() {
        return "WebSocketEvent{" +
                "eventType='" + eventType + '\'' +
                ", message='" + message + '\'' +
                ", status=" + status +
                ", timestamp=" + timestamp +
                ", correlationId='" + correlationId + '\'' +
                ", data=" + data +
                '}';
    }
}