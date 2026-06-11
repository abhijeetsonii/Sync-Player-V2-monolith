package com.example.demo.controller;

import com.example.demo.dto.RoomDto;
import com.example.demo.service.RoomPresenceService;
import com.example.demo.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class RoomController {
    
    private final RoomPresenceService roomPresenceService;
    private final RoomService roomService;

    @PostMapping("/create")
    public ResponseEntity<?> createRoom(@RequestBody Map<String, String> payload) {
        try {
            String roomName = payload.get("roomName");
            String ownerUsername = payload.get("ownerUsername");

            if (roomName == null || ownerUsername == null) {
                return ResponseEntity.badRequest().body("Room name and owner username are required.");
            }

            RoomDto newRoom = roomService.createRoom(roomName, ownerUsername);
            return ResponseEntity.status(HttpStatus.CREATED).body(newRoom);

        } catch (RuntimeException e) {
            // Catches "User not found" errors
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/capacity/{roomCode}")
    public ResponseEntity<Boolean> checkRoomCapacity(@PathVariable String roomCode) {
        // Returns true if there are 0 or 1 people. Returns false if there are 2.
        boolean hasSpace = roomPresenceService.canJoin(roomCode);
        return ResponseEntity.ok(hasSpace);
    }
}
