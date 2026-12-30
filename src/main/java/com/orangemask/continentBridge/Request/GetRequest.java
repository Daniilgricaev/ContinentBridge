package com.orangemask.continentBridge.Request;

import com.orangemask.continentBridge.Messages;
import com.orangemask.continentBridge.PollingManager;
import gg.jte.ContentType;
import gg.jte.TemplateEngine;
import gg.jte.TemplateException;
import gg.jte.output.StringOutput;
import gg.jte.resolve.DirectoryCodeResolver;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GetRequest {
    private final HandleRequest request = new HandleRequest();
    public void getRequest(SocketChannel channel,String userID, String[] method)throws IOException {
        try {
            DirectoryCodeResolver codeResolver = new DirectoryCodeResolver(Paths.get("src/main/resources/jte"));
            TemplateEngine templateEngine = TemplateEngine.create(codeResolver, ContentType.Html);
            Map<String , Object> stringObjectMap = new HashMap<>();
            StringOutput output = new StringOutput();
            stringObjectMap.put("messages", Messages.getMessages());
            stringObjectMap.put("currentChannel", channel);
            stringObjectMap.put("lastId" , Messages.actualID());
            if(userID == null){
                userID = UUID.randomUUID().toString();
            }
            stringObjectMap.put("userID", userID);
            String path = method[1];
            if(path.equals("/")) {
                templateEngine.render("index.jte", stringObjectMap, output);
                String httpGET = "HTTP/1.1 200 OK\r\n" +
                        "Content-Type: text/html; charset=UTF-8\r\n" +
                        "Content-Length: " + output.toString().getBytes(StandardCharsets.UTF_8).length + "\r\n" +
                        "Set-Cookie: clientId=" + userID + ";Path=/;HttpOnly\r\n" +
                        "\r\n" +
                        output;
                channel.write(ByteBuffer.wrap(httpGET.getBytes(StandardCharsets.UTF_8)));
                channel.close();
            }
            if(path.startsWith("/poll")){
                if(method.length >= 2){
                    int index = path.indexOf("=");
                    String sub = path.substring(index + 1);
                    long ID = Long.parseLong(sub);
                    PollingManager.getInstance().waitMessage(channel, ID);
                }
            }
        }catch(TemplateException Te){
            try {
                channel.close();
            }catch (IOException IOe){
                IOe.printStackTrace();
            }
            Te.printStackTrace();
        }catch (RuntimeException RTe){
            try {
                channel.close();
            }catch (IOException IOe){
                IOe.printStackTrace();
            }
        }
    }
}
