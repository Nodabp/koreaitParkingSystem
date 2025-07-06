package com.koreait.koreaitparkingsystem.controller.outVehicle;

import com.koreait.koreaitparkingsystem.dto.ExitResultDTO;
import com.koreait.koreaitparkingsystem.dto.MonthlyMemberDTO;
import com.koreait.koreaitparkingsystem.service.ExitService;
import com.koreait.koreaitparkingsystem.service.MonthlyFeeService;
import com.koreait.koreaitparkingsystem.service.MonthlyMemberService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;

import java.io.IOException;

@Log4j2
@WebServlet("/out.do")
public class OutController extends HttpServlet {

    private final ExitService exitService = ExitService.INSTANCE;
    private final MonthlyFeeService monthlyFeeService = MonthlyFeeService.INSTANCE;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        log.info("***************OUTCON(doPost)*************");
        String carNumber = req.getParameter("carNumber");

        ExitResultDTO result = exitService.processExit(carNumber);
        boolean isMonthly = monthlyFeeService.isMonthlyMember(carNumber);
        MonthlyMemberDTO member = MonthlyMemberService.INSTANCE.getMonthlyMember(carNumber);
        boolean isAnnual = isMonthly && MonthlyFeeService.INSTANCE.isEligibleForDiscount(member);
        
        req.setAttribute("isAnnual", isAnnual);
        req.setAttribute("result", result);
        req.setAttribute("isMonthly", isMonthly);
        log.info("result: {}, isMonthly: {}", result, isMonthly);

        req.getRequestDispatcher("/WEB-INF/views/out/out.jsp").forward(req, resp);
    }
}
