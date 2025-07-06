package com.koreait.koreaitparkingsystem.controller.login;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import lombok.extern.log4j.Log4j2;

@Log4j2
@WebServlet("/logout.do")
public class LogoutController extends HttpServlet {
    @Override
    protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws jakarta.servlet.ServletException, java.io.IOException {
        log.info("***************LogoutController(doGet)*************");

        // 세션 무효화
        req.getSession().invalidate();

        // 자동 로그인 쿠키 삭제
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("rememberAdmin".equals(cookie.getName())) {
                    Cookie deleteCookie = new Cookie("rememberAdmin", null);
                    deleteCookie.setMaxAge(0); // 즉시 만료
                    deleteCookie.setPath("/"); // 경로 일치 필수
                    resp.addCookie(deleteCookie);
                    log.info("자동 로그인 쿠키 삭제 완료");
                }
            }
        }

        // 로그인 페이지로 리다이렉트
        resp.sendRedirect(req.getContextPath() + "/login.do");
    }
}
