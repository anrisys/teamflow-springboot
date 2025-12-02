package com.anrisys.teamflow.chat.app.controller;

import java.security.Principal;

import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.anrisys.teamflow.chat.app.controller.dto.ChatMessageRequest;
import com.anrisys.teamflow.chat.app.controller.dto.WebSocketEvent;
import com.anrisys.teamflow.chat.app.service.ChatApplicationService;

@Controller
public class ChatWebSocketController {
	private final ChatApplicationService chatApplicationService;
	private final SimpMessagingTemplate messagingTemplate;
	
	public ChatWebSocketController(ChatApplicationService chatApplicationService,
			SimpMessagingTemplate messagingTemplate) {
		super();
		this.chatApplicationService = chatApplicationService;
		this.messagingTemplate = messagingTemplate;
	}
	
	public WebSocketEvent sendMessage(@Payload ChatMessageRequest request, Principal principal) {
		
	}
	
	public WebSocketEvent addUser(@Payload ChatMessageRequest request, SimpMessageHeaderAccessor headerAccessor) {
		headerAccessor.getSessionAttributes().put("username", request.getSender());
		return new WebSocketEvent("USER_JOINED", request.getSender() + " joined!");
	}
}
