package com.orangemask.continentBridge.Request;
import com.orangemask.continentBridge.Messages;
import com.orangemask.continentBridge.PollingManager;
import gg.jte.TemplateException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;

public class HandleRequest {
    private static final PollingManager longPolling = new PollingManager();
    public static void handleRequest(SelectionKey key) throws IOException {
        SocketChannel channel = (SocketChannel) key.channel();
        ByteBuffer buf = ByteBuffer.allocate(1024);
        Messages messages = new Messages();
        int byteRead = channel.read(buf);

        if(byteRead == -1){
            key.cancel();
            channel.close();
            System.out.println("Client disconnected ");
            return;
        }
        buf.flip();
        String message = new String(buf.array(),0,byteRead).trim();
        System.out.println(message);
        String[] lines = message.split("\r\n");
        if(lines.length > 0){
            String firstLine = lines[0];
            String[] method = firstLine.split(" ");
            if(method.length > 0){
                String res = method[0];
                System.out.println("Method :" + res);
                if(res.equals("GET")){
                    try {
                       GetRequest request = new GetRequest();
                       request.getRequest(channel,method);
                    }catch(TemplateException templateException){
                        templateException.printStackTrace();
                    }
                }
                if(res.equals("POST")){
                   PostRequest request = new PostRequest();
                   request.postRequest(channel,message,messages);
                }
            }
        }


    }
}
