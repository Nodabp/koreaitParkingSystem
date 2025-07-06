<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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
      <h1 class="mb-4">회원 상세 정보</h1>
      <div class="card shadow-sm border-0">
        <div class="card-header bg-dark text-white">
          <i class="fas fa-id-card me-2"></i> 회원 정보
        </div>
        <div class="card-body bg-light">
          <div class="row g-4">

            <div class="col-md-6">
              <label class="form-label fw-semibold">차량번호</label>
              <div class="form-control bg-white">${detail.member.carNumber}</div>
            </div>

            <div class="col-md-6">
              <label class="form-label fw-semibold">운전자명</label>
              <div class="form-control bg-white">${detail.member.driverName}</div>
            </div>

            <div class="col-md-6">
              <label class="form-label fw-semibold">전화번호</label>
              <div class="form-control bg-white">${detail.member.phone}</div>
            </div>

            <div class="col-md-6">
              <label class="form-label fw-semibold">시작일</label>
              <div class="form-control bg-white">${detail.member.startDate}</div>
            </div>

            <div class="col-md-6">
              <label class="form-label fw-semibold">종료일</label>
              <div class="form-control bg-white">${detail.member.endDate}</div>
            </div>

            <div class="col-md-6">
              <label class="form-label fw-semibold">회원 유형</label>
              <div class="form-control bg-white">
            <span class="badge ${detail.annual ? 'bg-dark text-white' : 'bg-light text-dark'}">
              ${detail.annual ? '연정액 회원' : '월정액 회원'}
            </span>
              </div>
            </div>

            <div class="col-md-6">
              <label class="form-label fw-semibold">월 요금</label>
              <div class="form-control bg-white">
                <fmt:formatNumber value="${detail.monthlyFee}" type="currency" currencySymbol="₩"/>
              </div>
            </div>

          </div>

          <div class="mt-4 d-flex gap-2">
            <a href="/editMember.do?carNumber=${detail.member.carNumber}" class="btn btn-dark shadow-sm">
              <i class="fas fa-edit me-1"></i> 수정
            </a>
            <c:url var="removeUrl" value="/removeMember.do">
              <c:param name="carNumber" value="${detail.member.carNumber}" />
            </c:url>
            <a href="${removeUrl}" class="btn btn-outline-secondary shadow-sm">
              <i class="fas fa-trash-alt me-1"></i> 삭제
            </a>
            <a href="/members.do" class="btn btn-outline-secondary shadow-sm">
              <i class="fas fa-times me-1"></i> 목록으로
            </a>
          </div>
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
</body>
</html>
