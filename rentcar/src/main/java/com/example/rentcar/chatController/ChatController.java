package com.example.rentcar.chatController;

import com.example.rentcar.model.ChatMessage;
import com.example.rentcar.service.MessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final MessageService messageService;

    public ChatController(MessageService messageService) {
        this.messageService = messageService;
    }

//    @MessageMapping("/chat.sendMessage")
//    @SendTo("/topic/public")
//    public ChatMessage sendMessages(ChatMessage message) {
//                ChatMessage newMessage = messageService.sendMessage(message);
//        return newMessage;
//    }

    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/public")
    public ChatMessage sendMessages(ChatMessage newMessage) {
       messageService.saveMessage(newMessage);
        return newMessage;
    }
}
