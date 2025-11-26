package com.example.websocketchat.dto;

public class MessageDTO {
    private String sender;
    private String recipient;
    private String content;
    private boolean isPrivate;

    public MessageDTO() {}

    public MessageDTO(String sender, String recipient, String content, boolean isPrivate) {
        this.sender = sender;
        this.recipient = recipient;
        this.content = content;
        this.isPrivate = isPrivate;
    }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public boolean isPrivate() { return isPrivate; }
    public void setPrivate(boolean aPrivate) { isPrivate = aPrivate; }
}
