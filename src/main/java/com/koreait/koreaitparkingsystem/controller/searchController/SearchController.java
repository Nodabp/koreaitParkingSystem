package com.koreait.koreaitparkingsystem.controller.searchController;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import lombok.extern.log4j.Log4j2;

@Log4j2
@WebServlet("/search.do")
public class SearchController extends HttpServlet {
    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws jakarta.servlet.ServletException, java.io.IOException {
        log.info("***************SearchController(doGet)*************");
        req.getRequestDispatcher("/WEB-INF/views/search/search.jsp").forward(req, resp);
    }
}
