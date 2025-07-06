package com.koreait.koreaitparkingsystem.service;


import com.koreait.koreaitparkingsystem.dto.ParkingLogWithCarDTO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public enum ParkingSpotStatusService {
    INSTANCE;

    public List<Map<String, Object>> getLiveParkingStatus() {
        List<ParkingLogWithCarDTO> logs = ParkingLogWithCarService.INSTANCE.getParkingLogWithCarDTO();

        return logs.stream()
                .filter(log -> log.getOutTime() == null) // 현재 주차 중인 차량만
                .map(log -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("spotNumber", log.getParkingSpot());
                    map.put("carNumber", log.getCarNumber());
                    map.put("driverName", log.getDriverName());
                    map.put("inTime", log.getInTime());
                    map.put("overstayed", log.getOverstayed());
                    return map;
                })
                .toList();
    }

}
