package com.koreait.koreaitparkingsystem.controller.pricingController;

import com.koreait.koreaitparkingsystem.dto.DiscountPolicyDTO;
import com.koreait.koreaitparkingsystem.dto.PricingPolicyDTO;
import com.koreait.koreaitparkingsystem.service.DiscountService;
import com.koreait.koreaitparkingsystem.service.PricingService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;

import java.io.IOException;
import java.util.List;

@Log4j2
@WebServlet (urlPatterns = {"/pricing.do"})
public class PricingController extends HttpServlet {
    private final PricingService pricingService = PricingService.INSTANCE;
    // 요금 관리 페이지 화면 열기 위해 사용
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. 요금 정책 조회
        List<PricingPolicyDTO> pricingList = PricingService.INSTANCE.searchAllPolicies();

        // 2. 할인 정책 조회
        List<DiscountPolicyDTO> discountList = DiscountService.INSTANCE.searchAllDiscounts();

        // 3. JSP에 전달
        req.setAttribute("pricingList", pricingList);
        req.setAttribute("discountList", discountList);

        // 4. 결과 메시지 있으면 전달
        String resultMessage = (String) req.getAttribute("resultMessage");
        if (resultMessage != null) {
            req.setAttribute("resultMessage", resultMessage);
        }

        req.getRequestDispatcher("/WEB-INF/views/pricing/pricing.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // 1. 요금 정책 업데이트
            PricingService.INSTANCE.editPricingPolicy(new PricingPolicyDTO(1, "기본요금",
                    Integer.parseInt(req.getParameter("baseFee")), 30, true, false));
            PricingService.INSTANCE.editPricingPolicy(new PricingPolicyDTO(2, "추가요금",
                    Integer.parseInt(req.getParameter("extraFee")), 30, true, false));
            PricingService.INSTANCE.editPricingPolicy(new PricingPolicyDTO(3, "일일최대요금",
                    Integer.parseInt(req.getParameter("maxFee")), 0, false, true));

            // 2. 할인 정책 업데이트
            DiscountService.INSTANCE.editDiscountPolicy(new DiscountPolicyDTO("disabled",
                    Integer.parseInt(req.getParameter("disabledDiscount"))));
            DiscountService.INSTANCE.editDiscountPolicy(new DiscountPolicyDTO("compact",
                    Integer.parseInt(req.getParameter("compactDiscount"))));
            DiscountService.INSTANCE.editDiscountPolicy(new DiscountPolicyDTO("electric",
                    Integer.parseInt(req.getParameter("electricDiscount"))));
            DiscountService.INSTANCE.editDiscountPolicy(new DiscountPolicyDTO("normal",
                    Integer.parseInt(req.getParameter("normalDiscount"))));

            req.setAttribute("resultMessage", "요금 및 할인 정책이 성공적으로 저장되었습니다.");
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("resultMessage", "저장 중 오류가 발생했습니다.");
        }

        doGet(req, resp); // 다시 조회 화면으로 이동 (리다이렉트 해도됨..)
    }

}