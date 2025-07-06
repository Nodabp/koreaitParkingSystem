<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<main class="container-fluid px-4">
    <h1 class="mt-4">주차관리 시스템 <small class="text-muted">반월당점</small></h1>
    <ol class="breadcrumb mb-4">
        <li class="breadcrumb-item active">대시보드</li>
    </ol>

    <!-- 요약 카드 영역 -->
    <div class="row">
        <div class="col-xl-3 col-md-6 mb-4">
            <div class="card border-start-primary shadow h-100 py-2 bg-light">
                <div class="card-body">
                    <div class="text-xs fw-bold text-dark text-uppercase mb-1">전체 주차 공간</div>
                    <div class="h5 mb-0 fw-bold text-gray-800">${spotSize}대</div>
                </div>
            </div>
        </div>

        <div class="col-xl-3 col-md-6 mb-4">
            <div class="card border-start-danger shadow h-100 py-2 bg-dark text-white">
                <div class="card-body">
                    <div class="text-xs fw-bold text-white text-uppercase mb-1">사용 중</div>
                    <div class="h5 mb-0 fw-bold">${usedCount}대</div>
                </div>
            </div>
        </div>

        <div class="col-xl-3 col-md-6 mb-4">
            <div class="card border-start-success shadow h-100 py-2 bg-secondary text-white">
                <div class="card-body">
                    <div class="text-xs fw-bold text-white text-uppercase mb-1">빈 자리</div>
                    <div class="h5 mb-0 fw-bold">${availableCount}대</div>
                </div>
            </div>
        </div>

        <div class="col-xl-3 col-md-6 mb-4">
            <div class="card border-start-dark shadow h-100 py-2 bg-light">
                <div class="card-body">
                    <div class="text-xs fw-bold text-dark text-uppercase mb-1">장시간 주차</div>
                    <div class="h5 mb-0 fw-bold text-gray-800">${overstayedCount}대</div>
                </div>
            </div>
        </div>
    </div>

    <!-- 주차 공간 현황 -->
<%--    <h2 class="mt-5">주차 공간 현황</h2>--%>
<%--    <div class="row row-cols-2 row-cols-md-5 g-4 mt-3">--%>
<%--        <c:forEach var="spot" items="${spots}">--%>
<%--            <div class="col">--%>
<%--                <div class="card text-center shadow--%>
<%--                    ${spot.isOccupied ? "bg-dark text-white border-start-danger" : "bg-light text-dark border-start-success"}">--%>
<%--                    <div class="card-body py-4">--%>
<%--                        <h5 class="card-title">P${spot.spotNumber}</h5>--%>
<%--                        <p class="card-text fw-semibold">--%>
<%--                                ${spot.isOccupied ? "사용 중" : "비어 있음"}--%>
<%--                        </p>--%>
<%--                    </div>--%>
<%--                </div>--%>
<%--            </div>--%>
<%--        </c:forEach>--%>
<%--    </div>--%>

    <h2 class="mt-5 text-black">주차 공간 현황</h2>
    <div class="row row-cols-2 row-cols-md-5 g-4 mt-3">
        <c:forEach var="spot" items="${spots}">
            <div class="col">
                <div class="card h-100 bg-white text-black border border-2 border-black shadow-sm">
                    <div class="card-body d-flex flex-column justify-content-between"
                            <c:forEach var="log" items="${liveStatus}">
                                <c:if test="${log.spotNumber == spot.spotNumber}">
                                    data-in-time="${log.inTime}"
                                </c:if>
                            </c:forEach>
                    >
                        <h5 class="card-title fw-bold">P${spot.spotNumber}</h5>

                        <c:choose>
                            <c:when test="${spot.isOccupied}">
                                <c:forEach var="log" items="${liveStatus}">
                                    <c:if test="${log.spotNumber == spot.spotNumber}">
                                        <p class="mb-1"><b><a href="vehicleOut.do?carNumber=${log.carNumber}" class="text-dark text-decoration-none">${log.carNumber}</a></b></p>
                                        <p class="mb-1 small">운전자: ${log.driverName}</p>
                                        <p class="live-duration small"> 계산 중...</p>
                                        <c:if test="${log.overstayed}">
                                            <span class="badge bg-black text-white">장기 주차</span>
                                        </c:if>
                                    </c:if>
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <p> 비어 있음</p>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>



</main>
