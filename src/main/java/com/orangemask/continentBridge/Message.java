package com.orangemask.continentBridge;

import java.nio.channels.SocketChannel;

public class Message {
    private String message;
    private SocketChannel sender;
    private Long id;
    private String userID;

    public Message(){}
    public Message(Long id, String  userID, String message, SocketChannel sender){
        this.id = id;
        this.userID = userID;
        this.message = message;
        this.sender = sender;
    }

    public String getUserID(){
        return userID;
    }

    public void setUserID(String userID){
        this.userID = userID;
    }

    public String getMessage() {
        return message;
    }

    public SocketChannel getSender() {
        return sender;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setSender(SocketChannel sender) {
        this.sender = sender;
    }

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
}
