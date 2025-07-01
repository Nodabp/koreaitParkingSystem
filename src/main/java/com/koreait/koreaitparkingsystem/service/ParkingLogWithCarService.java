//package com.koreait.koreaitparkingsystem.service;
//
//import com.koreait.koreaitparkingsystem.dto.CarDTO;
//import com.koreait.koreaitparkingsystem.dto.ParkingLogDTO;
//import com.koreait.koreaitparkingsystem.dto.ParkingLogWithCarDTO;
//import com.koreait.koreaitparkingsystem.util.MapperUtil;
//import org.modelmapper.ModelMapper;
//
//import java.util.List;
//import java.util.Map;
//import java.util.function.Function;
//import java.util.stream.Collectors;
//
//public enum ParkingLogWithCarService {
//    INSTANCE;
//
//    private final ModelMapper modelMapper = MapperUtil.INSTANCE.getInstance();
//    private final CarService carService = CarService.INSTANCE;
//    private final ParkingLogService
//
//    List<ParkingLogDTO> logs = parkingLogService.getAllLogs();
//    Map<String, CarDTO> carMap = CarService.getCa()
//            .stream()
//            .collect(Collectors.toMap(CarDTO::getCarNumber, Function.identity()));
//
//    List<ParkingLogWithCarDTO> viewList = logs.stream()
//            .map(log -> {
//                CarDTO car = carMap.get(log.getCarNumber());
//                return ParkingLogWithCarDTO.builder()
//                        .carNumber(log.getCarNumber())
//                        .carTypeCode(log.getCarTypeCode())
//                        .parkingSpot(log.getParkingSpot())
//                        .inTime(log.getInTime())
//                        .outTime(log.getOutTime())
//                        .fee(log.getFee())
//                        .driverName(car != null ? car.getDriverName() : null)
//                        .phone(car != null ? car.getPhone() : null)
//                        .build();
//            })
//            .collect(Collectors.toList());
//}
