package com.anrisys.teamflow.chat.app.service.command;

public record NewPersonalChatCommand(String sender, String recipient, String message) {}
