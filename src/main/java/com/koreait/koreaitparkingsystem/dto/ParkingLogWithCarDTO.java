package com.koreait.koreaitparkingsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Date;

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

    public Date getInTimeAsDate() {
        return inTime != null ? java.sql.Timestamp.valueOf(inTime) : null;
    }

    public Date getOutTimeAsDate() {
        return outTime != null ? java.sql.Timestamp.valueOf(outTime) : null;
    }

    public String getCarTypeName() {
        return switch (carTypeCode) {
            case "compact" -> "경차";
            case "disabled" -> "장애인";
            case "electric" -> "전기차";
            case "normal" -> "일반";
            default -> "기타";
        };
    }
    // 계산된 필드
    public boolean getOverstayed() {
        LocalDateTime baseTime = (outTime != null) ? outTime : LocalDateTime.now();
        return outTime == null && Duration.between(inTime, baseTime).toHours() >= 12;
    }


}
