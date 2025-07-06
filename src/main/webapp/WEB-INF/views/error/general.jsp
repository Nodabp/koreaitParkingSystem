<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="ko">
<head>
  <meta charset="UTF-8">
  <title>에러 발생</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-white text-black d-flex align-items-center justify-content-center vh-100">
<div class="text-center">
  <h1 class="display-4 fw-bold">😓 오류가 발생했습니다</h1>
  <p class="lead mt-3">요청하신 페이지를 처리하는 중 문제가 발생했습니다.</p>
  <p class="text-muted">관리자에게 문의하거나, 잠시 후 다시 시도해주세요.</p>
  <a href="${pageContext.request.contextPath}/main.do" class="btn btn-dark mt-4">메인으로 돌아가기</a>
</div>
</body>
</html>