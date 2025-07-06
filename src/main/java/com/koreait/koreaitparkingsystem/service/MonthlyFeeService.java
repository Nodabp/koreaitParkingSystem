package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dto.MonthlyMemberDTO;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public enum MonthlyFeeService {
    INSTANCE;

    private static final int BASE_MONTHLY_FEE = 120000;

    //    public boolean isEligibleForDiscount(MonthlyMemberDTO member) {
//        if (member == null || member.getStartDate() == null) return false;
//        return ChronoUnit.MONTHS.between(member.getStartDate(), LocalDate.now()) >= 12;
//    } -> 계산실수. 현제일 기준으로 잡은 문제.
    public boolean isEligibleForDiscount(MonthlyMemberDTO member) {
        if (member == null || member.getStartDate() == null || member.getEndDate() == null) return false;
        return ChronoUnit.MONTHS.between(member.getStartDate(), member.getEndDate()) >= 12;
    }

    public int getMonthlyFee(MonthlyMemberDTO member) {
        return isEligibleForDiscount(member) ? (int) (BASE_MONTHLY_FEE * 0.9) : BASE_MONTHLY_FEE;
    }

    public boolean isMonthlyMember(String carNumber) {
        return MonthlyMemberService.INSTANCE.getMonthlyMember(carNumber) != null;
    }
}