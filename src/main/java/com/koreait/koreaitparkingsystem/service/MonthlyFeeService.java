package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dto.MonthlyMemberDTO;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public enum MonthlyFeeService {
    INSTANCE;

    // 기본 월 정액 비용.
    private static final int BASE_MONTHLY_FEE = 120000;

    // 연회원 판단 (12개월 이상)
    public boolean isEligibleForDiscount(MonthlyMemberDTO member) {
        return ChronoUnit.MONTHS.between(member.getStartDate(), LocalDateTime.now()) >= 12;
    }

    // 월정액 비용 반환( 1년 이상이면 할인 10프로 )
    public int getMonthlyFee(MonthlyMemberDTO member) {
        return isEligibleForDiscount(member) ? (int) (BASE_MONTHLY_FEE * 0.9) : BASE_MONTHLY_FEE;
    }

    // 월정액인지 판단하는 메서드를 활용해서 boolean 값으로 확인.
    public boolean isMonthlyMember(String carNumber) {
        return MonthlyMemberService.INSTANCE.getMonthlyMember(carNumber) != null;
    }
}