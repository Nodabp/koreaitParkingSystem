package com.koreait.koreaitparkingsystem.service;


import com.koreait.koreaitparkingsystem.dao.ParkingLogDAO;
import com.koreait.koreaitparkingsystem.dto.CarDTO;
import com.koreait.koreaitparkingsystem.dto.ExitResultDTO;
import com.koreait.koreaitparkingsystem.dto.ParkingLogDTO;
import com.koreait.koreaitparkingsystem.vo.ParkingLogVO;
import lombok.extern.log4j.Log4j2;


import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Objects;


@Log4j2
public enum ExitService {
    INSTANCE;

        private final CarService carService = CarService.INSTANCE;
        private final ParkingLogDAO parkingLogDAO = ParkingLogDAO.INSTANCE;
        private final ParkingLogService parkingLogService = ParkingLogService.INSTANCE;
        private final MonthlyFeeService monthlyFeeService = MonthlyFeeService.INSTANCE;
        private final CalcService calcService = CalcService.INSTANCE;
        private final ParkingSpotService parkingSpotService = ParkingSpotService.INSTANCE;

        public ExitResultDTO processExit(String carNumber) {

            CarDTO car = carService.getCar(carNumber);

            ParkingLogDTO dto = parkingLogService.searchActiveLog(carNumber);

            if (dto == null) return ExitResultDTO.fail("주차 기록 없음");

            LocalDateTime inTime = dto.getInTime();
            LocalDateTime outTime = LocalDateTime.now();

            int fee = 0;

            if (!monthlyFeeService.isMonthlyMember(carNumber)) {
                fee = calcService.calculateFee(inTime, outTime, Objects.requireNonNull(car).getCarTypeCode());
            } // car 의 npe 는 인텔리제이에서 요구하는 방향으로 설계.

            parkingLogDAO.updateExit(carNumber, Timestamp.valueOf(outTime), fee);
            parkingSpotService.releaseSpot(dto.getParkingSpot());

            int longParkingDays = calcService.countLongParkingDays(inTime, outTime);
            return ExitResultDTO.success(carNumber, fee, longParkingDays);
    }


}
