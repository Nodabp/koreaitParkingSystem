package com.koreait.koreaitparkingsystem.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParkingLogWithCarServiceTest {

    ParkingLogWithCarService parkingLogWithCarService = ParkingLogWithCarService.INSTANCE;
    @Test
    void getParkingLogWithCarDTO() {
        parkingLogWithCarService.getParkingLogWithCarDTO().forEach(System.out::println);
    }
    void logWithCar() {

    }
}