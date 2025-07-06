<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!-- Vehicle In Page -->

<c:if test="${not empty message}">
    <script>alert("${message}");</script>
</c:if>

<c:if test="${not empty error}">
    <script>alert("입차 실패: ${error}");</script>
</c:if>

<!DOCTYPE html>

<html lang="ko">
<head>
    <meta charset="UTF-8"/>
    <title>코리아 IT 주차관리 시스템</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <script src="/assets/js/scripts.js"></script>
    <!-- Bootstrap 5 CSS (CDN) -->
    <link href="/assets/css/styles.css" rel="stylesheet">

    <!--폰트 어썸 임폿 -->
    <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>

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
            <h1 class="mb-4">입차 관리</h1>
            <ol class="breadcrumb mb-4">
                <li class="breadcrumb-item active">입차 등록</li>
            </ol>

            <div class="card shadow-sm border-0">
                <div class="card-header bg-dark text-white">
                    <i class="fas fa-sign-in-alt me-2"></i> 차량 입차 등록
                </div>
                <div class="card-body bg-light">
                    <form action="${pageContext.request.contextPath}/entry.do" method="post" class="row g-4">

                        <div class="col-md-6">
                            <label for="carNumber" class="form-label fw-semibold">차량번호</label>
                            <input type="text" name="carNumber" id="carNumber" class="form-control" required placeholder="예: 12가3456" />
                        </div>

                        <div class="col-md-6">
                            <label for="carTypeCode" class="form-label fw-semibold">차량 유형</label>
                            <select name="carTypeCode" id="carTypeCode" class="form-select" required>
                                <option value="normal" selected>일반</option>
                                <option value="disabled">장애인</option>
                                <option value="compact">경차</option>
                            </select>
                        </div>

                        <div class="col-md-6">
                            <label for="driverName" class="form-label fw-semibold">운전자명</label>
                            <input type="text" name="driverName" id="driverName" class="form-control" required placeholder="홍길동" />
                        </div>

                        <div class="col-md-6">
                            <label for="phone" class="form-label fw-semibold">연락처</label>
                            <input type="text" name="phone" id="phone" class="form-control" required placeholder="010-1234-5678" />
                        </div>

                        <div class="col-md-6">
                            <label for="inTime" class="form-label fw-semibold">입차 시간</label>
                            <input type="text" name="inTime" id="inTime" class="form-control bg-light"
                                   value="<%= new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date()) %>"
                                   readonly />
                        </div>

                        <div class="col-12 d-flex gap-2 mt-3">
                            <button type="submit" class="btn btn-dark shadow-sm">
                                <i class="fas fa-plus-circle me-1"></i> 입차 등록
                            </button>
                            <a href="/" class="btn btn-outline-secondary shadow-sm">
                                <i class="fas fa-home me-1"></i> 메인으로
                            </a>
                        </div>
                    </form>
                </div>
            </div>
        </main>

        <!-- footer 영역 -->
        <%@ include file="../layout/footer.jsp" %>
    </div>
</div>


<!-- Bootstrap JS (Popper + Bootstrap Bundle) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"
        crossorigin="anonymous"></script>

<!-- 부트스트랩 기본 js 임포트 -->
<script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.8.0/Chart.min.js" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/umd/simple-datatables.min.js"
        crossorigin="anonymous"></script>

</body>
</html>
