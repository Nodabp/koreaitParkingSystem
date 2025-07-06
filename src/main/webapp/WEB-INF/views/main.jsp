<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>

<html lang="ko">
<head>
    <meta charset="UTF-8"/>
    <title>코리아 IT 주차관리 시스템</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <script src="../../assets/js/scripts.js"></script>
    <!-- Bootstrap 5 CSS (CDN) -->
    <link href="../../assets/css/styles.css" rel="stylesheet">
    <!--폰트 어썸 임폿 -->
    <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>

</head>

<body class="sb-nav-fixed">
<!-- topbar 영역-->
<%@ include file="layout/topbar.jsp" %>
<div id="layoutSidenav">
    <!-- sidebar 영역 -->
    <%@ include file="layout/sidebar.jsp" %>
    <div id="layoutSidenav_content">
        <!-- 여기서 부터 메인 작업 시작. -->
        <%@ include file="dashboard/dashboard.jsp" %>

        <!-- footer 영역 -->
        <%@ include file="layout/footer.jsp" %>
    </div>
</div>

<!-- Bootstrap JS (Popper + Bootstrap Bundle) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"
        crossorigin="anonymous"></script>

<!-- 부트스트랩 기본 js 임포트 -->
<script src="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/umd/simple-datatables.min.js"
        crossorigin="anonymous"></script>
<script>
    document.addEventListener('DOMContentLoaded', () => {
        // 코드 구현은 ai 사용함. ( 포멧팅 시간 단축 )
        function updateDurations() {
            const now = new Date();
            document.querySelectorAll('.live-duration').forEach(el => {
                const container = el.closest('.card-body');
                const inTimeStr = container.getAttribute('data-in-time');
                if (!inTimeStr) return;

                const inTime = new Date(inTimeStr.replace(' ', 'T'));
                if (isNaN(inTime)) {
                    el.textContent = "시간 계산 오류!";
                    return;
                }

                const diffMs = now - inTime;
                const diffMins = Math.floor(diffMs / 60000);
                const hours = Math.floor(diffMins / 60);
                const minutes = diffMins % 60;

                el.textContent = '주차 중: '+hours+'시간'+ minutes+'분';

                // console.log(hours)
                // console.log(minutes)
            });
        }

        updateDurations();
        setInterval(updateDurations, 60000);
    });
</script>
</body>
</html>
