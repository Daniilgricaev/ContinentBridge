package com.orangemask.continentBridge.Request;

import com.orangemask.continentBridge.Message;
import com.orangemask.continentBridge.Messages;
import com.orangemask.continentBridge.PollingManager;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;

public class PostRequest {
    public void postRequest(SocketChannel channel, String userID, String message)throws IOException {
        int headerEdge = message.indexOf("\r\n\r\n");
        if(headerEdge != -1){
            String body = message.substring(headerEdge + 4);
            if(body.startsWith("message=")){
                Messages.setMessages(channel ,userID, body.substring("message=".length()));
            }
        }
        String httpPOST = "HTTP/1.1 200 OK\r\n" +
                "Location: /\r\n" +
                "Content-Length: 0\r\n" +
                "\r\n";
        channel.write(ByteBuffer.wrap(httpPOST.getBytes(StandardCharsets.UTF_8)));
        Message messageUser = new Message(Messages.actualID(),userID,message,channel);
        PollingManager.getInstance().notifyMessage(messageUser);
        channel.close();
    }
}
