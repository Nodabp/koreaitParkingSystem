package com.koreait.koreaitparkingsystem.service;

import com.koreait.koreaitparkingsystem.dao.DiscountPolicyDAO;

import java.time.Duration;
import java.time.LocalDateTime;

public enum CalcService {
    INSTANCE;
        private final PricingService pricingService = PricingService.INSTANCE;

        private final int BASE_RATE = pricingService.searchPriceById(1);
        private final int DAILY_MAX = pricingService.searchPriceById(3);
        private static final int MINUTES_PER_DAY = 1440;

        // 인타임 , 아웃타임을, 차량번호를 받아서 요금을반환하는 메서드.
        public int calculateFee(LocalDateTime inTime, LocalDateTime outTime, String carTypeCode) {
            long totalMinutes = Duration.between(inTime, outTime).toMinutes();
            if (totalMinutes < 30) totalMinutes = 30;

            int fullDays = (int)(totalMinutes / MINUTES_PER_DAY);
            long remainingMinutes = totalMinutes % MINUTES_PER_DAY;

            int fee = fullDays * DAILY_MAX;
            fee += (int)Math.ceil(remainingMinutes / 30.0) * BASE_RATE;

            int discountRate = DiscountPolicyDAO.INSTANCE.selectDiscountRate(carTypeCode);
            return fee - (fee * discountRate / 100);
        }

        public int countLongParkingDays(LocalDateTime inTime, LocalDateTime outTime) {
            return (int)(Duration.between(inTime, outTime).toHours() / 24);
        }
}
