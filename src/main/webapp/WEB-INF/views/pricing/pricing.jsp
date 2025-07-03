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
        <main class="container-fluid px-4 py-4">
            <h1 class="mb-4">요금 설정</h1>
            <ol class="breadcrumb mb-4">
                <li class="breadcrumb-item active">요금 및 할인 정책</li>
            </ol>

            <!-- 알림 메시지 -->
            <c:if test="${not empty resultMessage}">
                <script>alert("${resultMessage}");</script>
            </c:if>

            <div class="card shadow-sm border-0">
                <div class="card-header bg-dark text-white">
                    <i class="fas fa-coins me-2"></i> 요금 및 할인 설정
                </div>
                <div class="card-body bg-light">
                    <form method="post" action="${pageContext.request.contextPath}/pricing.do" class="row g-4">

                        <!-- 기본 요금 -->
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">기본 1시간 요금</label>
                            <input type="number" name="baseFee" class="form-control" value="${pricingList[0].price}" required />
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">30분당 추가 요금</label>
                            <input type="number" name="extraFee" class="form-control" value="${pricingList[1].price}" required />
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">일일 최대 요금</label>
                            <input type="number" name="maxFee" class="form-control" value="${pricingList[2].price}" required />
                        </div>

                        <!-- 할인율 -->
                        <div class="col-md-6">
                            <label class="form-label fw-semibold">장애인 할인율 (%)</label>
                            <input type="number" name="disabledDiscount" class="form-control" value="${discountList[0].discountRate}" required />
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">경차 할인율 (%)</label>
                            <input type="number" name="compactDiscount" class="form-control" value="${discountList[1].discountRate}" required />
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">전기차 할인율 (%)</label>
                            <input type="number" name="electricDiscount" class="form-control" value="${discountList[2].discountRate}" required />
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">일반 할인율 (%)</label>
                            <input type="number" name="normalDiscount" class="form-control" value="${discountList[3].discountRate}" required />
                        </div>

                        <div class="col-12 d-flex gap-2 mt-3">
                            <button type="submit" class="btn btn-primary shadow-sm">
                                <i class="fas fa-save me-1"></i> 저장
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </main>


        <%@ include file="../layout/footer.jsp" %>
    </div>
</div>

<!-- JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
</body>
</html>