package com.orangemask.continentBridge.Request;

import com.orangemask.continentBridge.Message;
import com.orangemask.continentBridge.Messages;
import com.orangemask.continentBridge.PollingManager;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;

public class PostRequest {
    private final PollingManager polling = new PollingManager();
    public void postRequest(SocketChannel channel, String message, Messages messages)throws IOException {
        int index = message.indexOf("\r\n\r\n");
        if(index != -1){
            String body = message.substring(index + 4);
            String start= "";
            for(int i = 0;i <= 7;i++){
                char a = body.charAt(i);
                start = start + a;
            }
            if(start.equals("message=")){
                String cleanMessage = body.substring(8);
                messages.setMessages(channel , cleanMessage);
            }
        }

        String httpPOST = "HTTP/1.1 200 OK\r\n" +
                "Location: /\r\n" +
                "Content-Length: 0\r\n" +
                "\r\n";
        channel.write(ByteBuffer.wrap(httpPOST.getBytes(StandardCharsets.UTF_8)));
        Message messageUser = new Message(Messages.actualID(),message,channel);
        polling.notifyMessage(messageUser);
        channel.close();
    }
}
