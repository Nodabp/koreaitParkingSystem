<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!-- Membership Management Page -->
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
            <h1 class="mb-4">회원 목록</h1>

            <ol class="breadcrumb mb-4">
                <li class="breadcrumb-item active">정액제 회원 정보</li>
            </ol>

            <div class="card shadow-sm border-0">
                <div class="card-header bg-dark text-white">
                    <i class="fas fa-users me-2"></i> 등록된 회원 정보
                </div>
                <div class="card-body bg-light">
                    <div class="table-responsive">
                        <table id="membersTable" class="table table-bordered table-hover align-middle mb-0">
                            <thead class="table-secondary text-center">
                            <tr>
                                <th>차량번호</th>
                                <th>운전자명</th>
                                <th>전화번호</th>
                                <th>시작일</th>
                                <th>종료일</th>
                                <th>회원유형</th>
                                <th>월 요금</th>
                            </tr>
                            </thead>
                            <tbody class="text-center">
                            <c:forEach var="member" items="${members}">
                                <tr>
                                    <td>
                                        <c:url var="editUrl" value="/memberDetail.do">
                                            <c:param name="carNumber" value="${member.carNumber}"/>
                                        </c:url>
                                        <a href="${editUrl}" class="text-decoration-none text-dark fw-bold">
                                            <c:out value="${member.carNumber}"/>
                                        </a>
                                    </td>
                                    <td><c:out value="${member.driverName}"/></td>
                                    <td><c:out value="${member.phone}"/></td>
                                    <td>${member.startDate}</td>
                                    <td>${member.endDate}</td>
                                    <td>
                                        <span class="badge ${member.annual ? 'text-bg-dark' : 'border border-dark text-dark'}">
                                                ${member.annual ? '연정액' : '월정액'}
                                        </span>
                                    </td>
                                    <td>
                                        <fmt:formatNumber value="${member.monthlyFee}" type="currency"
                                                          currencySymbol="₩"/>
                                    </td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>

            <div class="row mt-3">
                <div class="d-flex justify-content-end">
                    <a href="/addMember.do" class="btn btn-dark shadow-sm">
                        <i class="fas fa-user-plus me-1"></i> 회원 등록
                    </a>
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


<!-- simple-datatables -->
<script src="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/umd/simple-datatables.min.js"
        crossorigin="anonymous"></script>

<!-- 추후 js 파일 out 고려 -->
<script>
    window.addEventListener('DOMContentLoaded', () => {
        const table = document.getElementById('membersTable');
        if (table) {
            new simpleDatatables.DataTable(table, {
                perPage: 20,
                perPageSelect: [5, 10, 20, 50],
                labels: {
                    perPage: "페이지당 항목 수",
                    noRows: "표시할 데이터가 없습니다",
                    info: "총 {rows}건 중 {start}~{end} 표시 중",
                    searchPlaceholder: "검색어 입력...",
                    searchTitle: "검색"
                }
            });
        }
    });
</script>
</body>
</html>
