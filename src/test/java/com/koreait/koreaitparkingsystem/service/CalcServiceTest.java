package com.koreait.koreaitparkingsystem.service;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class CalcServiceTest {

    private final CalcService calcService = CalcService.INSTANCE;


    @Test
    void calculateFee() {
        System.out.println(calcService.calculateFee(LocalDateTime.now(), LocalDateTime.now().plusDays(1), "normal"));
    }

    @Test
    void countLongParkingDays() {
        System.out.println(calcService.countLongParkingDays(LocalDateTime.now(), LocalDateTime.now().plusDays(3)));
    }
}