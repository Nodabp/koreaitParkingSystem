<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8"/>
    <title>코리아 IT 주차관리 시스템</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <script src="/assets/js/scripts.js"></script>
    <link href="/assets/css/styles.css" rel="stylesheet">
    <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>
</head>

<body class="sb-nav-fixed">
<%@ include file="../layout/topbar.jsp" %>
<div id="layoutSidenav">
    <%@ include file="../layout/sidebar.jsp" %>
    <div id="layoutSidenav_content">
        <main class="container-fluid px-4">
            <h1 class="mt-4">요금 설정</h1>

            <!-- ✅ 성공/실패 메시지 출력 -->
            <c:if test="${not empty resultMessage}">
                <script>alert("${resultMessage}");</script>
            </c:if>

            <form method="post" action="/pricing.do" class="mt-3">
                <!-- 기본 요금 -->
                <div class="row mb-3">
                    <label class="col-sm-2 col-form-label">기본 1시간 요금</label>
                    <div class="col-sm-4">
                        <input type="number" name="baseFee" class="form-control" value="${pricingList[0].price}" required/>
                    </div>
                </div>

                <div class="row mb-3">
                    <label class="col-sm-2 col-form-label">30분당 추가 요금</label>
                    <div class="col-sm-4">
                        <input type="number" name="extraFee" class="form-control" value="${pricingList[1].price}" required/>
                    </div>
                </div>

                <div class="row mb-3">
                    <label class="col-sm-2 col-form-label">일일 최대 요금</label>
                    <div class="col-sm-4">
                        <input type="number" name="maxFee" class="form-control" value="${pricingList[2].price}" required/>
                    </div>
                </div>

                <!-- 할인율 -->
                <div class="row mb-3">
                    <label class="col-sm-2 col-form-label">장애인 할인율 (%)</label>
                    <div class="col-sm-4">
                        <input type="number" name="disabledDiscount" class="form-control" value="${discountList[0].discountRate}" required/>
                    </div>
                </div>

                <div class="row mb-3">
                    <label class="col-sm-2 col-form-label">경차 할인율 (%)</label>
                    <div class="col-sm-4">
                        <input type="number" name="compactDiscount" class="form-control" value="${discountList[1].discountRate}" required/>
                    </div>
                </div>

                <div class="row mb-3">
                    <label class="col-sm-2 col-form-label">전기차 할인율 (%)</label>
                    <div class="col-sm-4">
                        <input type="number" name="electricDiscount" class="form-control" value="${discountList[2].discountRate}" required/>
                    </div>
                </div>

                <div class="row mb-3">
                    <label class="col-sm-2 col-form-label">일반 할인율 (%)</label>
                    <div class="col-sm-4">
                        <input type="number" name="normalDiscount" class="form-control" value="${discountList[3].discountRate}" required/>
                    </div>
                </div>

                <div class="d-flex gap-2">
                    <button type="submit" class="btn btn-primary">저장</button>
                </div>
            </form>
        </main>

        <%@ include file="../layout/footer.jsp" %>
    </div>
</div>

<!-- JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
</body>
</html>