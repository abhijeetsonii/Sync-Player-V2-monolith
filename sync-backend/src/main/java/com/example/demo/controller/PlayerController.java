package com.example.demo.controller;

import com.example.demo.model.PlayerAction;
import com.example.demo.model.SignalMessage;
import com.example.demo.model.ChatMessage;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class PlayerController {

    // 1. Notice the {roomId} in the mapping, and the @DestinationVariable capturing it!
    @MessageMapping("/room/{roomId}/sync")
    @SendTo("/topic/{roomId}") 
    public PlayerAction sync(@DestinationVariable String roomId, PlayerAction action) {
        return action;
    }

    @MessageMapping("/room/{roomId}/chat")
    @SendTo("/topic/{roomId}")
    public ChatMessage handleChat(@DestinationVariable String roomId, ChatMessage message) {
        System.out.println("Chat in room " + roomId + " from " + message.getSender() + ": " + message.getContent());
        return message;
    }

    @MessageMapping("/room/{roomId}/signal")
    @SendTo("/topic/{roomId}")
    public SignalMessage handleSignal(@DestinationVariable String roomId, SignalMessage message) {
        System.out.println("Signal in room " + roomId + " from " + message.getSender() + ": " + message.getType());
        return message;
    }
}