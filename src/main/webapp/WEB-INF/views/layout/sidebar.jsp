<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<div id="layoutSidenav_nav">
    <nav class="sb-sidenav accordion sb-sidenav-light bg-white border-end" id="sidenavAccordion">
        <div class="sb-sidenav-menu">
            <div class="nav">
                <div class="sb-sidenav-menu-heading fs-6 text-muted">MENU</div>

                <a class="nav-link d-flex align-items-center gap-2 text-dark" href="/main.do">
                    <i class="fas fa-tachometer-alt fa-fw"></i>
                    <span class="fs-6">대시 보드</span>
                </a>
                <a class="nav-link d-flex align-items-center gap-2 text-dark" href="/entry.do">
                    <i class="fa-solid fa-square-parking fa-fw"></i>
                    <span class="fs-6">차량 입차</span>
                </a>
                <a class="nav-link d-flex align-items-center gap-2 text-dark" href="/vehicleOut.do">
                    <i class="fa-solid fa-car-rear fa-fw"></i>
                    <span class="fs-6">차량 출차</span>
                </a>
                <a class="nav-link d-flex align-items-center gap-2 text-dark" href="/search.do">
                    <i class="fa-solid fa-magnifying-glass fa-fw"></i>
                    <span class="fs-6">차량 검색</span>
                </a>
                <a class="nav-link d-flex align-items-center gap-2 text-dark" href="/members.do">
                    <i class="fa-solid fa-list fa-fw"></i>
                    <span class="fs-6">회원 관리</span>
                </a>
                <a class="nav-link d-flex align-items-center gap-2 text-dark" href="/pricing.do">
                    <i class="fa-solid fa-won-sign fa-fw"></i>
                    <span class="fs-6">요금 관리</span>
                </a>
            </div>
        </div>
        <div class="sb-sidenav-footer bg-light text-muted fs-7">
            <c:if test="${not empty sessionScope.admin}">
                <div class="small">Logged in as:</div>
                ${sessionScope.admin.username}님 로그인 중
            </c:if>
        </div>
    </nav>
</div>





