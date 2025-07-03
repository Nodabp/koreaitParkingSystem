package com.koreait.koreaitparkingsystem.controller.searchController;

import com.koreait.koreaitparkingsystem.dto.ParkingLogWithCarDTO;
import com.koreait.koreaitparkingsystem.service.ParkingLogWithCarService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import lombok.extern.log4j.Log4j2;

import java.util.List;

@Log4j2
@WebServlet("/search.do")
public class SearchController extends HttpServlet {


    private static final ParkingLogWithCarService parkingLogWithCarService = ParkingLogWithCarService.INSTANCE;

    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws jakarta.servlet.ServletException, java.io.IOException {
        log.info("***************SearchController(doGet)*************");
        List<ParkingLogWithCarDTO> dtos = parkingLogWithCarService.getParkingLogWithCarDTO();
        req.setAttribute("Logs", dtos);
        req.getRequestDispatcher("/WEB-INF/views/search/search.jsp").forward(req, resp);


    }
}
