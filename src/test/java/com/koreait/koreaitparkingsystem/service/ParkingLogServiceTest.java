package com.koreait.koreaitparkingsystem.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParkingLogServiceTest {

    ParkingLogService parkingLogService = ParkingLogService.INSTANCE;

    @Test
    void addParkingLog() {
    }

    @Test
    void editExitLog() {
    }

    @Test
    void searchActiveLog() {
    }

    @Test
    void searchLastLog() {
    }

    @Test
    void searchLongTermLogs() {
        parkingLogService.searchLongTermLogs(12)
                .forEach(System.out::println);
    }

    @Test
    void searchAllLogs() {
    }

    @Test
    void removeLog() {
    }
}