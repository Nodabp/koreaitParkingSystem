<!-- Vehicle Out Page -->
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>

<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>코리아 IT 주차관리 시스템</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <script src="/assets/js/scripts.js"></script>
    <!-- Bootstrap 5 CSS (CDN) -->
    <link href="/assets/css/styles.css" rel="stylesheet">
    <!--폰트 어썸 임폿 -->
    <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>

    <script>
        window.onload = function () {
            <c:choose>
            <c:when test="${result.success}">
            let message = "출차 완료 \n" +
                "차량번호: ${result.carNumber}\n" +
                "요금: ${result.fee}원\n" +
                "장시간 주차 횟수: ${result.longParkingDays}회\n";
            <c:if test="${isMonthly}">
            message += "※ 정액제 회원입니다.\n";
            </c:if>
            <c:if test="${isAnnual}">
            message += "※ 연정액 할인 적용됨 (10%)\n";
            </c:if>
            alert(message);
            </c:when>
            <c:otherwise>
            alert("출차 실패 \n사유: ${result.message}");
            </c:otherwise>
            </c:choose>
        }
    </script>

</head>

<body class="sb-nav-fixed">
<!-- topbar 영역-->
<%@ include file="../layout/topbar.jsp" %>
<div id="layoutSidenav">
    <!-- sidebar 영역 -->
    <%@ include file="../layout/sidebar.jsp" %>
    <div id="layoutSidenav_content">
        <!-- 여기서 부터 메인 작업 시작. -->
        <main class="container-fluid px-4 py-4">
            <h2 class="mb-4">출차 결과</h2>

            <c:choose>
                <c:when test="${result.success}">
                    <div class="card shadow-sm border-0 mb-4">
                        <div class="card-header bg-dark text-white">
                            <i class="fas fa-car me-2"></i> 출차 완료
                        </div>
                        <div class="card-body bg-light">
                            <ul class="list-group list-group-flush">
                                <li class="list-group-item">
                                    <b>차량번호:</b> ${result.carNumber}
                                </li>
                                <li class="list-group-item">
                                    <b>요금:</b> <fmt:formatNumber value="${result.fee}" type="currency" currencySymbol="₩"/>
                                </li>
                                <li class="list-group-item">
                                    <b>장시간 주차 횟수:</b> ${result.longParkingDays}회
                                </li>
                                <c:if test="${isMonthly}">
                                    <li class="list-group-item">
                                        <span class="badge bg-dark text-white">정액제 회원</span>
                                    </li>
                                </c:if>
                                <c:if test="${isAnnual}">
                                    <li class="list-group-item">
                                        <span class="badge bg-light text-dark border border-dark">연정액 할인 적용됨 (10%)</span>
                                    </li>
                                </c:if>
                            </ul>
                        </div>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="alert alert-danger" role="alert">
                        출차 실패: ${result.message}
                    </div>
                </c:otherwise>
            </c:choose>

            <div class="d-flex justify-content-end">
                <a href="/" class="btn btn-outline-dark shadow-sm">
                    <i class="fas fa-home me-1"></i> 돌아가기
                </a>
            </div>
        </main>
        <!-- footer 영역 -->
        <%@ include file="../layout/footer.jsp" %>
    </div>
</div>



<!-- Bootstrap JS (Popper + Bootstrap Bundle) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>

<!-- 부트스트랩 기본 js 임포트 -->
<script src="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/umd/simple-datatables.min.js" crossorigin="anonymous"></script>
</body>
</html>
