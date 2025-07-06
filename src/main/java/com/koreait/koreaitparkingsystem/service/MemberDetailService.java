package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dto.MemberDetailDTO;
import com.koreait.koreaitparkingsystem.dto.MonthlyMemberDTO;

public enum MemberDetailService {
    INSTANCE;

    private final MonthlyMemberService memberService = MonthlyMemberService.INSTANCE;
    private final MonthlyFeeService feeService = MonthlyFeeService.INSTANCE;

    public MemberDetailDTO getMemberDetail(String carNumber) {
        MonthlyMemberDTO member = memberService.getMonthlyMember(carNumber);

        if (member == null) return null;

        boolean isAnnual = feeService.isEligibleForDiscount(member);
        int fee = feeService.getMonthlyFee(member);

        return MemberDetailDTO.builder()
                .member(member)
                .isAnnual(isAnnual)
                .monthlyFee(fee)
                .build();
    }
}
