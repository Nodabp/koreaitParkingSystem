package com.koreait.koreaitparkingsystem.controller.members;

import com.koreait.koreaitparkingsystem.dto.MemberListDTO;
import com.koreait.koreaitparkingsystem.dto.MonthlyMemberDTO;
import com.koreait.koreaitparkingsystem.service.MonthlyFeeService;
import com.koreait.koreaitparkingsystem.service.MonthlyMemberService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

@Log4j2
@WebServlet("/members.do")
public class MembersController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<MonthlyMemberDTO> members = MonthlyMemberService.INSTANCE.getMonthlyMembers();

        List<MemberListDTO> list = members.stream().map(member -> {
            boolean isAnnual = MonthlyFeeService.INSTANCE.isEligibleForDiscount(member);
            int fee = MonthlyFeeService.INSTANCE.getMonthlyFee(member);

            return MemberListDTO.builder()
                    .carNumber(member.getCarNumber())
                    .driverName(member.getDriverName())
                    .phone(member.getPhone())
                    .startDate(member.getStartDate())
                    .endDate(member.getEndDate())
                    .isAnnual(isAnnual)
                    .monthlyFee(fee)
                    .build();
        }).toList();

        log.info(list);

        req.setAttribute("members", list);
        req.getRequestDispatcher("/WEB-INF/views/member/member.jsp").forward(req, resp);
    }
}