package com.example.demo.service;

import com.example.demo.dto.RoomDto;
import com.example.demo.entity.Room;
import com.example.demo.entity.User;
import com.example.demo.repository.RoomRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    @Transactional
    public RoomDto createRoom(String roomName, String ownerUsername) {
        // 1. Find the user who is creating the room
        User owner = userRepository.findByUsername(ownerUsername)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Build the Room entity
        Room room = Room.builder()
                .roomName(roomName)
                .roomCode(generateRoomCode())
                .owner(owner)
                .build();

        // 3. Save to the database
        Room savedRoom = roomRepository.save(room);

        // 4. Return the safe DTO
        return RoomDto.builder()
                .roomCode(savedRoom.getRoomCode())
                .roomName(savedRoom.getRoomName())
                .ownerUsername(savedRoom.getOwner().getUsername())
                .createdAt(savedRoom.getCreatedAt())
                .build();
    }

    //  Helper Method: Generates a random 6-character alphanumeric code 
    private String generateRoomCode() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder code = new StringBuilder();
        Random rnd = new Random();
        while (code.length() < 6) {
            int index = (int) (rnd.nextFloat() * chars.length());
            code.append(chars.charAt(index));
        }
        return code.toString();
    }
}
