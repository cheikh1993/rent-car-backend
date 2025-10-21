package com.example.rentcar.service;

import com.example.rentcar.model.ChatMessage;
import com.example.rentcar.repository.MessageRepository;
import org.springframework.stereotype.Service;


@Service
public class MessageServiceImp implements MessageService {

    private final MessageRepository messageRepository;

    public MessageServiceImp(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @Override
    public ChatMessage saveMessage(ChatMessage message) {
          messageRepository.save(message) ;
        return message;
    }
}
