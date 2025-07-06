package com.koreait.koreaitparkingsystem.controller.outVehicle;


import com.koreait.koreaitparkingsystem.dto.ExitResultDTO;
import com.koreait.koreaitparkingsystem.service.ExitService;
import com.koreait.koreaitparkingsystem.service.MonthlyFeeService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;

import java.io.IOException;

@Log4j2
@WebServlet("/vehicleOut.do")
public class vehicleOutController extends HttpServlet {
    private final ExitService exitService = ExitService.INSTANCE;
    private final MonthlyFeeService monthlyFeeService = MonthlyFeeService.INSTANCE;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String carNumber = req.getParameter("carNumber");


        req.getRequestDispatcher("/WEB-INF/views/out/vehicleOut.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        log.info("***************vehicleOutController(doPost)*************");
        String carNumber = req.getParameter("carNumber");

        ExitResultDTO result = exitService.processExit(carNumber);
        boolean isMonthly = monthlyFeeService.isMonthlyMember(carNumber);

        req.setAttribute("result", result);
        req.setAttribute("isMonthly", isMonthly);

        req.getRequestDispatcher("/WEB-INF/views/out/out.jsp").forward(req, resp);
    }
}
