package com.koreait.koreaitparkingsystem.controller;

import com.koreait.koreaitparkingsystem.dto.CarParkingLogDTO;
import com.koreait.koreaitparkingsystem.dto.CarStatusDTO;
import com.koreait.koreaitparkingsystem.service.CarStatusService;
import jakarta.servlet.http.HttpServlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/search.do")
public class SearchController extends HttpServlet {
    private final CarStatusService carStatusService = CarStatusService.INSTANCE; // 서비스 클래스 싱글톤 사용

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String keyword = req.getParameter("keyword"); // 검색어 파라미터 받기
            String pageParam = req.getParameter("page");  // 페이지 번호 파라미터 받기

            int page;
            try {
                // page 파라미터가 없거나 잘못되었을 경우 1페이지로 설정
                page = (pageParam == null || pageParam.isBlank()) ? 1 : Integer.parseInt(pageParam);
                if (page < 1) page = 1;
            } catch (NumberFormatException e) {
                page = 1; // 숫자 변환 실패 시 1페이지로 설정
            }

            // ✅ 주차 현황 정보 조회 (전체 공간 수, 사용 중인 공간 수)
            int total = carStatusService.getTotalSpots(); // 전체 공간 수 조회
            int used = carStatusService.getUsedSpots();   // 사용 중인 공간 수 조회
            int empty = total - used;                     // 빈 자리 계산

            // JSP로 전달할 주차장 현황 정보 세팅
            req.setAttribute("total", total);
            req.setAttribute("used", used);
            req.setAttribute("emptySpot", empty);

            // ✅ 검색어가 있을 경우 2글자 이상인지 검사
            if (keyword != null && !keyword.isBlank() && keyword.trim().length() < 2) {
                // 2글자 미만이면 오류 메시지와 함께 빈 결과 전달
                req.setAttribute("error", "검색어는 2글자 이상 입력해주세요.");
                req.setAttribute("carList", List.of()); // 빈 리스트 전달
                req.setAttribute("page", 1);
                req.setAttribute("totalCount", 0);
                req.setAttribute("totalPage", 0);
                req.setAttribute("pageSize", 5);
                req.setAttribute("keyword", keyword); // 검색어 유지
                req.getRequestDispatcher("/WEB-INF/views/search/search.jsp").forward(req, resp);
                return;
            }

            // ✅ 검색어에 따른 차량 리스트 전체 조회
            List<CarStatusDTO> allList = carStatusService.getStatusList(keyword); // 전체 검색 결과
            int totalCount = allList.size(); // 총 검색 결과 개수
            int pageSize = 5; // 한 페이지당 5개 출력
            int totalPage = (totalCount / pageSize) + (totalCount % pageSize > 0 ? 1 : 0); // 총 페이지 수 계산

            // ✅ 페이지 번호가 범위 초과 시 보정
            if (totalPage == 0) page = 1;
            else if (page > totalPage) page = totalPage;

            // ✅ 현재 페이지에서 출력할 데이터 범위 계산
            int start = (page - 1) * pageSize;
            int end = Math.min(start + pageSize, totalCount);
            List<CarStatusDTO> pageList = (start < totalCount) ? allList.subList(start, end) : List.of(); // 부분 리스트 추출

            // ✅ JSP로 전달할 데이터 세팅
            req.setAttribute("carList", pageList);     // 현재 페이지의 차량 리스트
            req.setAttribute("page", page);             // 현재 페이지 번호
            req.setAttribute("totalCount", totalCount); // 전체 검색 결과 수
            req.setAttribute("totalPage", totalPage);   // 전체 페이지 수
            req.setAttribute("pageSize", pageSize);     // 한 페이지당 개수
            req.setAttribute("keyword", keyword);       // 검색어 유지

            // ✅ 검색 페이지로 forward
            req.getRequestDispatcher("/WEB-INF/views/search/search.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace(); // 오류 로그 출력

            // ✅ 예외 발생 시 기본값 세팅 후 에러 메시지와 함께 JSP로 이동
            req.setAttribute("error", "검색 중 시스템 오류가 발생했습니다.");
            req.setAttribute("carList", List.of());
            req.setAttribute("page", 1);
            req.setAttribute("totalCount", 0);
            req.setAttribute("totalPage", 0);
            req.setAttribute("pageSize", 5);
            req.getRequestDispatcher("/WEB-INF/views/search/search.jsp").forward(req, resp);
        }
    }
}
