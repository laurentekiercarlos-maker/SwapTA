package com.example.bernalesjasminlaurente;

public class Message {
    private String sender;
    private String content;
    private String time;
    private int color;

    public Message(String sender, String content, String time, int color) {
        this.sender = sender;
        this.content = content;
        this.time = time;
        this.color = color;
    }

    public String getSender() { return sender; }
    public String getContent() { return content; }
    public String getTime() { return time; }
    public int getColor() { return color; }
    public String getInitial() { return sender.substring(0, 1); }
}