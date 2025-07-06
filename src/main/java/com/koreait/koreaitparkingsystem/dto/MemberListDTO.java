package com.koreait.koreaitparkingsystem.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class MemberListDTO {
    private String carNumber;
    private String driverName;
    private String phone;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean isAnnual;
    private int monthlyFee;
}
