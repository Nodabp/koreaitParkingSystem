package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dto.CarDTO;
import com.koreait.koreaitparkingsystem.dto.ParkingLogDTO;
import com.koreait.koreaitparkingsystem.dto.ParkingLogWithCarDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum ParkingLogWithCarService {
    INSTANCE;

    private final CarService carService = CarService.INSTANCE;
    private final ParkingLogService parkingLogService = ParkingLogService.INSTANCE;

    public List<ParkingLogWithCarDTO> getParkingLogWithCarDTO() {
        List<ParkingLogDTO> logs = parkingLogService.searchAllLogs();
        Map<String, CarDTO> carMap = carService.getAllCars()
                .stream()
                .collect(Collectors.toMap(CarDTO::getCarNumber, Function.identity()));

        List<ParkingLogWithCarDTO> viewList = new ArrayList<>();
        for (ParkingLogDTO parkingLogDTO : logs) {
            CarDTO car = carMap.get(parkingLogDTO.getCarNumber());
            ParkingLogWithCarDTO apply = ParkingLogWithCarDTO.builder()
                    .carNumber(parkingLogDTO.getCarNumber())
                    .carTypeCode(parkingLogDTO.getCarTypeCode())
                    .parkingSpot(parkingLogDTO.getParkingSpot())
                    .inTime(parkingLogDTO.getInTime())
                    .outTime(parkingLogDTO.getOutTime()!=null?parkingLogDTO.getOutTime():null)
                    .fee(parkingLogDTO.getFee())
                    .driverName(car != null ? car.getDriverName() : null)
                    .phone(car != null ? car.getPhone() : null)
                    .build();
            viewList.add(apply);
        }
        return viewList;
    }

}
