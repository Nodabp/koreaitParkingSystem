package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dto.MonthlyMemberDTO;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MonthlyMemberServiceTest {
    MonthlyMemberService monthlyMemberService = MonthlyMemberService.INSTANCE;

    @Test
    void getMonthlyMembers() {
    }

    @Test
    void getMonthlyMember() {
    }

    @Test
    void isValidMonthlyMember() {
    }

    @Test
    void addMonthlyMember() {
        MonthlyMemberDTO dto = MonthlyMemberDTO.builder()
                .carNumber("123456")
                .driverName("a")
                .phone("010-1234-5678")
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusMonths(1))
                .build();
        monthlyMemberService.addMonthlyMember(dto);

    }

    @Test
    void editMonthlyMember() {
    }

    @Test
    void removeMonthlyMember() {
    }
}