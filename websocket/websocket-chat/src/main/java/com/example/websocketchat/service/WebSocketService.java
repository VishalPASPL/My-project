package com.example.websocketchat.service;

import com.example.websocketchat.dto.MessageDTO;

import java.util.List;

public interface WebSocketService {
    void sendPublicMessage(MessageDTO message);
    void sendPrivateMessage(MessageDTO message);
    List<MessageDTO> getMessageHistory();
}
