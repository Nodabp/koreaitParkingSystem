package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dto.CarDTO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExitServiceTest {
    private final ExitService exitService = ExitService.INSTANCE;

    @Test
    void processExit() {
        System.out.println(exitService.processExit("551122"));
    }
}