<!-- Vehicle Out Page -->
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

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
        
        <main class="container-fluid px-4 py-4">
            <h1 class="mb-4">출차 관리</h1>
            <ol class="breadcrumb mb-4">
                <li class="breadcrumb-item active">출차 처리</li>
            </ol>

            <div class="card shadow-sm border-0">
                <div class="card-header bg-dark text-white">
                    <i class="fas fa-sign-out-alt me-2"></i> 차량 출차
                </div>
                <div class="card-body bg-light">
                    <form action="${pageContext.request.contextPath}/out.do" method="post" class="row g-3">
                        <div class="col-md-6">
                            <label for="carNumber" class="form-label fw-semibold">차량 번호</label>
                            <input type="text" id="carNumber" name="carNumber" class="form-control" placeholder="예: 12가3456" required />
                        </div>

                        <div class="col-12 d-flex gap-2 mt-3">
                            <button type="submit" class="btn btn-primary shadow-sm">
                                <i class="fas fa-sign-out-alt me-1"></i> 출차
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
