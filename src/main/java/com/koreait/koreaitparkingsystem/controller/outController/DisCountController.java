package com.koreait.koreaitparkingsystem.controller.outController;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;

import java.io.IOException;

@Log4j2
@WebServlet("/disCount.do")
public class DisCountController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        log.info("***************DisCountController(doGet)*************");
        req.getRequestDispatcher("/WEB-INF/views/out/disCount.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        log.info("***************DisCountController(doPost)*************");
        String carNumber = req.getParameter("carNumber");
        log.info("carNumber: {}", carNumber);
        req.setAttribute("carNumber", carNumber);
    }
}
