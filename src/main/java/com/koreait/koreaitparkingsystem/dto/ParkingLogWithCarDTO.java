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

public class ParkingLogWithCarDTO {

    private String carNumber;
    private String carTypeCode;
    private int parkingSpot;
    private String driverName;
    private String phone;
    private LocalDateTime inTime;
    private LocalDateTime outTime;
    private int fee; // 일단 비워둠.
}
