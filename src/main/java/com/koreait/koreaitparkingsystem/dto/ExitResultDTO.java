package com.koreait.koreaitparkingsystem.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@ToString

public class ExitResultDTO {
    private final String carNumber;
    private final int fee;
    private final int longParkingDays;
    private final boolean success;
    private final String message;

    public static ExitResultDTO success(String carNumber, int fee, int longParkingDays) {
        return new ExitResultDTO(carNumber, fee, longParkingDays, true, "출차 완료");
    }

    public static ExitResultDTO fail(String message) {
        return new ExitResultDTO(null, 0, 0, false, message);
    }



}
