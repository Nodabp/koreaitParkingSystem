package com.koreait.koreaitparkingsystem.controller.members;

import com.koreait.koreaitparkingsystem.dto.MemberDetailDTO;
import com.koreait.koreaitparkingsystem.service.MemberDetailService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/memberDetail.do")

public class MemberDetailController extends HttpServlet {

    private final MemberDetailService detailService = MemberDetailService.INSTANCE;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String carNumber = req.getParameter("carNumber");

        MemberDetailDTO detailDTO = detailService.getMemberDetail(carNumber);

        if (detailDTO == null) {
            req.setAttribute("error", "해당 차량의 회원 정보가 존재하지 않습니다.");
            req.getRequestDispatcher("/WEB-INF/views/member/member.jsp").forward(req, resp);
            return;
        }

        req.setAttribute("detail", detailDTO);
        req.getRequestDispatcher("/WEB-INF/views/member/memberDetail.jsp").forward(req, resp);
    }
}
