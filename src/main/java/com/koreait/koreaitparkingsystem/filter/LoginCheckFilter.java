package com.koreait.koreaitparkingsystem.filter;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.log4j.Log4j2;

import java.io.IOException;

@Log4j2
@WebFilter("/*")
public class LoginCheckFilter extends HttpFilter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        HttpSession session = request.getSession(false);

        String uri = request.getRequestURI();

        // 정적 리소스, 로그인 관련 요청은 필터 제외
        if (uri.startsWith("/assets/") ||
                uri.endsWith(".css") || uri.endsWith(".js") ||
                uri.equals("/login.do") || uri.equals("/logout.do")) {
            chain.doFilter(req, res);
            return;
        }

        // 로그인 체크
        if (session != null && session.getAttribute("admin") != null) {
            chain.doFilter(req, res);
        } else {
            log.warn("비로그인 사용자 접근 차단: {} → /login.do", uri);
            response.sendRedirect("/login.do");
        }
    }
}
