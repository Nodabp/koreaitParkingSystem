<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
    <%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

    <main class="container-fluid px-4 py-4">
      <h1 class="mb-4">회원 정보 수정</h1>
      <div class="card shadow-sm border-0">
        <div class="card-header bg-dark text-white">
          <i class="fas fa-user-edit me-2"></i> 회원 정보 수정
        </div>
        <div class="card-body bg-light">
          <form action="${pageContext.request.contextPath}/editMember.do" method="post" class="row g-4">

            <div class="col-md-6">
              <label for="carNumber" class="form-label fw-semibold">차량번호</label>
              <input type="text" class="form-control bg-light" id="carNumber" name="carNumber"
                     value="${member.carNumber}" readonly />
            </div>

            <div class="col-md-6">
              <label for="driverName" class="form-label fw-semibold">운전자명</label>
              <input type="text" class="form-control" id="driverName" name="driverName"
                     value="${member.driverName}" required />
            </div>

            <div class="col-md-6">
              <label for="phone" class="form-label fw-semibold">전화번호</label>
              <input type="tel" class="form-control" id="phone" name="phone"
                     value="${member.phone}" required />
            </div>

            <div class="col-md-6">
              <label for="startDate" class="form-label fw-semibold">시작일</label>
              <input type="date" class="form-control" id="startDate" name="startDate"
                     value="${member.startDate}" required />
            </div>

            <div class="col-md-6">
              <label for="endDate" class="form-label fw-semibold">종료일</label>
              <input type="date" class="form-control" id="endDate" name="endDate"
                     value="${member.endDate}" required />
            </div>

            <div class="col-12 d-flex gap-2 mt-3">
              <button type="submit" class="btn btn-primary shadow-sm">
                <i class="fas fa-save me-1"></i> 수정 완료
              </button>

              <c:url var="editUrl" value="/removeMember.do">
                <c:param name="carNumber" value="${member.carNumber}" />
              </c:url>
              <a href="${editUrl}" class="btn btn-danger shadow-sm">
                <i class="fas fa-trash-alt me-1"></i> 삭제
              </a>

              <a href="/members.do" class="btn btn-outline-secondary shadow-sm">
                <i class="fas fa-times me-1"></i> 취소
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
