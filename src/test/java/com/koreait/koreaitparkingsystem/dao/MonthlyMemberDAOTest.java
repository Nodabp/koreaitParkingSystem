package com.koreait.koreaitparkingsystem.dao;

import com.koreait.koreaitparkingsystem.vo.MonthlyMemberVO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MonthlyMemberDAOTest {
    private final MonthlyMemberDAO monthlyMemberDAO = MonthlyMemberDAO.INSTANCE;

    @Test
    void selectMonthlyMembers() {
    }

    @Test
    void selectByCarNumber() {
    }

    @Test
    void isValidMember() {
        System.out.println(monthlyMemberDAO.isValidMember("77사7777"));
    }

    @Test
    void insertMember() {
        MonthlyMemberVO monthlyMemberVO = MonthlyMemberVO.builder()
                .carNumber("123456")
                .phone("010-1234-5678")
                .driverName("abc")
                .startDate(java.time.LocalDate.now())
                .endDate(java.time.LocalDate.now().plusMonths(1))
                .build();
        monthlyMemberDAO.insertMember(monthlyMemberVO);
    }

    @Test
    void updateMember() {
    }

    @Test
    void deleteMemberByCarNumber() {
        monthlyMemberDAO.deleteMemberByCarNumber("123456");
    }
}