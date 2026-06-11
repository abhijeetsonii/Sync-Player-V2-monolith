package com.example.demo.service;

import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;
import org.springframework.web.socket.messaging.SessionSubscribeEvent;

import java.util.concurrent.ConcurrentHashMap;

@Component
public class RoomPresenceService {
    // Tracks how many people are in a specific room code
    private final ConcurrentHashMap<String, Integer> roomCounts = new ConcurrentHashMap<>();
    
    // Remembers which room a specific WebSocket session belongs to
    private final ConcurrentHashMap<String, String> sessionRooms = new ConcurrentHashMap<>();

    // 1. Check if a room has space
    public boolean canJoin(String roomCode) {
        return roomCounts.getOrDefault(roomCode, 0) < 2;
    }

    // 2. Automatically triggers when a React client calls stompClient.subscribe()
    @EventListener
    public void handleSubscribeEvent(SessionSubscribeEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        String destination = accessor.getDestination();
        String sessionId = accessor.getSessionId();

        // Extract the room code from the topic URL (e.g., /topic/A1B2C3)
        if (destination != null && destination.startsWith("/topic/")) {
            String roomCode = destination.substring(7);
            
            // Add to room count and map the session
            roomCounts.merge(roomCode, 1, Integer::sum);
            sessionRooms.put(sessionId, roomCode);
            
            System.out.println("User joined room " + roomCode + ". Total: " + roomCounts.get(roomCode));
        }
    }

    // 3. Automatically triggers when a tab is closed or internet is lost
    @EventListener
    public void handleDisconnectEvent(SessionDisconnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        String sessionId = accessor.getSessionId();

        // Find which room this dead session belonged to
        String roomCode = sessionRooms.remove(sessionId);
        
        if (roomCode != null) {
            // Subtract 1 from the room count. If it hits 0, delete the room from memory.
            roomCounts.computeIfPresent(roomCode, (key, count) -> count > 1 ? count - 1 : null);
            System.out.println("User left room " + roomCode + ". Total left: " + roomCounts.getOrDefault(roomCode, 0));
        }
    }
}
