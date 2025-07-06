<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!-- Search Page -->
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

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

</head>

<body class="sb-nav-fixed">
<!-- topbar 영역-->
<%@ include file="../layout/topbar.jsp" %>
<div id="layoutSidenav">
    <!-- sidebar 영역 -->
    <%@ include file="../layout/sidebar.jsp" %>
    <div id="layoutSidenav_content">
        <!-- 여기서 부터 메인 작업 시작. -->
        <main>
            <div class="container-fluid px-4">
                <h1 class="mt-4">차량 목록</h1>
                <ol class="breadcrumb mb-4">
                    <li class="breadcrumb-item active">차량 정보 조회</li>
                </ol>

                <div class="card shadow-sm border-0">
                    <div class="card-header bg-dark text-white">
                        <i class="fas fa-table me-2"></i> 차량 정보
                    </div>
                    <div class="card-body bg-light">
                        <div class="table-responsive">
                            <table id="membersTable" class="table table-bordered table-hover align-middle mb-0">
                                <thead class="table-secondary text-center">
                                <tr>
                                    <th>차량번호</th>
                                    <th>차량종류</th>
                                    <th>주차구역</th>
                                    <th>운전자명</th>
                                    <th>전화번호</th>
                                    <th>입차 시간</th>
                                    <th>출차 시간</th>
                                    <th>주차 요금</th>
                                    <th>장시간 주차</th>
                                </tr>
                                </thead>
                                <tbody class="text-center">
                                <c:forEach var="log" items="${Logs}">
                                    <tr>
                                        <td><c:out value="${log.carNumber}" /></td>
                                        <td><c:out value="${log.carTypeName}" /></td>
                                        <td><c:out value="${log.parkingSpot}" /></td>
                                        <td><c:out value="${log.driverName}" /></td>
                                        <td><c:out value="${log.phone}" /></td>
                                        <td>
                                            <fmt:formatDate value="${log.inTimeAsDate}" pattern="yyyy-MM-dd HH:mm" />
                                        </td>
                                        <td>
                                            <c:choose>
                                                <c:when test="${not empty log.outTimeAsDate}">
                                                    <fmt:formatDate value="${log.outTimeAsDate}" pattern="yyyy-MM-dd HH:mm" />
                                                </c:when>
                                                <c:otherwise>-</c:otherwise>
                                            </c:choose>
                                        </td>
                                        <td><c:out value="${log.fee}" default="0" /> 원</td>
                                        <td><c:out value="${log.overstayed}"/></td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
        </main>
        <!-- footer 영역 -->
        <%@ include file="../layout/footer.jsp" %>
    </div>
</div>

<!-- simple-datatables.min.js-->
<script src="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/umd/simple-datatables.min.js" crossorigin="anonymous"></script>
<script>
    document.addEventListener('DOMContentLoaded', () => {
        const table = document.getElementById('membersTable');
        if (!table) return;

        const dataTable = new simpleDatatables.DataTable(table, {
            perPage: 20,
            perPageSelect: [5, 10, 20, 50],
            labels: {
                perPage: "페이지당 항목 수",
                noRows: "표시할 데이터가 없습니다",
                info: "총 {rows}건 중 {start}~{end} 표시 중",
                searchPlaceholder: "검색어 입력...",
                searchTitle: "검색",

            }
        });

        // DOM이 완전히 구성된 후 검색어 적용
        setTimeout(() => {
            const params = new URLSearchParams(window.location.search);
            const keyword = params.get("carNumber");

            const searchInput = document.querySelector('.datatable-input');
            if (keyword && searchInput) {
                searchInput.value = keyword;

                searchInput.dispatchEvent(new Event('input', { bubbles: true }));
            }
        }, 300);
    });

</script>
</body>
</html>
