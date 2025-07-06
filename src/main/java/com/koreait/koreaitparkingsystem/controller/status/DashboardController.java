package com.koreait.koreaitparkingsystem.controller.status;

import com.koreait.koreaitparkingsystem.dto.ParkingLogWithCarDTO;
import com.koreait.koreaitparkingsystem.dto.ParkingSpotDTO;
import com.koreait.koreaitparkingsystem.service.ParkingLogWithCarService;
import com.koreait.koreaitparkingsystem.service.ParkingSpotService;
import com.koreait.koreaitparkingsystem.service.ParkingSpotStatusService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.log4j.Log4j2;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Log4j2
@WebServlet("/main.do")
public class DashboardController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);

        // 로그인 관리 처리.
        if (session == null || session.getAttribute("admin") == null) {
            log.warn("비로그인 사용자의 대시보드 접근 시도");
            resp.sendRedirect(req.getContextPath() + "/login.do");
            return;
        }

        //추가 구현
        List<Map<String, Object>> liveStatus = ParkingSpotStatusService.INSTANCE.getLiveParkingStatus();
        req.setAttribute("liveStatus", liveStatus);

        log.info(liveStatus);

        // 대시보드 구현.
        List<ParkingSpotDTO> spots = ParkingSpotService.INSTANCE.getParkingSpots();
        int usedCount = (int) spots.stream().filter(ParkingSpotDTO::isOccupied).count();
        int spotSize = spots.size();
        int availableCount = spotSize - usedCount;

        // 전체 주차공간 , 주차공간 넓이 , 사용중인자리 , 사용가능자리.
        req.setAttribute("spots", spots);
        req.setAttribute("spotSize", spotSize);
        req.setAttribute("usedCount", usedCount);
        req.setAttribute("availableCount", availableCount);

        // 장시간 주차 계산
        List<ParkingLogWithCarDTO> dtos = ParkingLogWithCarService.INSTANCE.getParkingLogWithCarDTO();
        long overstayedCount = dtos.stream()
                .filter(ParkingLogWithCarDTO::getOverstayed)
                .count();
        req.setAttribute("overstayedCount", overstayedCount);

        req.getRequestDispatcher("/WEB-INF/views/main.jsp").forward(req, resp);
    }

}
