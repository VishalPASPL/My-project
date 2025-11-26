package com.example.websocketchat.service.impl;

import com.example.websocketchat.dto.MessageDTO;
import com.example.websocketchat.service.WebSocketService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class WebSocketServiceImpl implements WebSocketService {

    private final List<MessageDTO> messageHistory = new ArrayList<>();

    public void sendPublicMessage(MessageDTO message) {
        messageHistory.add(message); // Store message in history
    }

    public void sendPrivateMessage(MessageDTO message) {
        // Private messages are not stored in history for privacy reasons
    }

    public List<MessageDTO> getMessageHistory() {
        return new ArrayList<>(messageHistory); // Return a copy of message history
    }
}
