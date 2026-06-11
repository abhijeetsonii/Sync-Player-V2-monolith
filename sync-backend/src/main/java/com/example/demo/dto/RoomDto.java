package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class RoomDto {
    private String roomCode;
    private String roomName;
    private String ownerUsername; 
    private LocalDateTime createdAt;
}
