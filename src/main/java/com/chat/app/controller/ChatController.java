package com.chat.app.controller;
//will hanle all the incoimgn message and broadcats them

import com.chat.app.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController {

    //when any message is received at /app/sendMessage this end point it get broadcasted to all the clienht connected to /topic/messsage
    @MessageMapping("/sendMessage") //maps websockt messages to destinaton client will sne the message to the endpoint
    @SendTo("/topic/messages")//tell spring to broadcast all the return value of sendMessage to all the uers that are subscribed to the perticyuler topic
    public ChatMessage sendMessage(ChatMessage message){
        return message;
    }

    @GetMapping("/chat")
    public String chat(){
        return "chat";
    }

}
