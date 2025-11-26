package com.example.websocketchat.controller;

import com.example.websocketchat.dto.MessageDTO;
import com.example.websocketchat.service.WebSocketService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class WebSocketController {

    private final WebSocketService webSocketService;
    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketController(WebSocketService webSocketService, SimpMessagingTemplate messagingTemplate) {
        this.webSocketService = webSocketService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/public")
    @SendTo("/topic/public")
    public MessageDTO sendPublicMessage(MessageDTO message) {
        webSocketService.sendPublicMessage(message);
        return message;
    }

    @MessageMapping("/private")
    public void sendPrivateMessage(MessageDTO message) {
        String recipient = message.getRecipient();
        messagingTemplate.convertAndSendToUser(recipient, "/queue/private", message);
    }

    @MessageMapping("/history")
    @SendTo("/topic/history")
    public List<MessageDTO> getHistory() {
        return webSocketService.getMessageHistory();
    }
}
