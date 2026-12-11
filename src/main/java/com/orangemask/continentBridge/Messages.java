package com.orangemask.continentBridge;

import java.nio.channels.SocketChannel;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicLong;

public class Messages {
    private static final Queue<Message>messages = new ConcurrentLinkedDeque<>();
    private static final AtomicLong id = new AtomicLong(0);
    private static final AtomicLong userId = new AtomicLong(0);
    private static long messageID;
    private static String userID;
    public static void setMessages(SocketChannel sender, String userID, String message){
        messageID = id.incrementAndGet();
        messages.add(new Message(messageID,userID,message,sender));
    }
    public static long actualID(){
       return id.get();
    }
    public static int queueSize(){
        return messages.size();
    }
    public static Queue<Message> getMessages() {
        return messages;
    }
}