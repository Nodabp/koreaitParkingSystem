package com.koreait.koreaitparkingsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ParkingSpotStatusDTO {
    private int spotNumber;
    private boolean isOccupied;
    private String carNumber;
    private LocalDateTime inTime;
}
