<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Financial Analytics | PayFlow</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">
</head>
<body>

<div class="app-layout">

    <!-- Sidebar Navigation -->
    <aside class="sidebar">
        <div class="sidebar-header">
            <div class="sidebar-logo-icon">
                <svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
                    <path d="M12 2v20M17 5H9.5a3.5 3.5 0 0 0 0 7h5a3.5 3.5 0 0 1 0 7H6"></path>
                </svg>
            </div>
            <span class="sidebar-brand">PayFlow</span>
        </div>

        <nav class="sidebar-nav">
            <a href="${pageContext.request.contextPath}/customer/dashboard" class="nav-item">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="3" width="7" height="7"></rect><rect x="14" y="3" width="7" height="7"></rect><rect x="14" y="14" width="7" height="7"></rect><rect x="3" y="14" width="7" height="7"></rect></svg>
                Dashboard
            </a>
            <a href="${pageContext.request.contextPath}/customer/wallet" class="nav-item">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="2" y="5" width="20" height="14" rx="2"></rect><line x1="2" y1="10" x2="22" y2="10"></line></svg>
                Wallet
            </a>
            <a href="${pageContext.request.contextPath}/customer/transfer" class="nav-item">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><line x1="22" y1="2" x2="11" y2="13"></line><polygon points="22 2 15 22 11 13 2 9 22 2"></polygon></svg>
                Transfer
            </a>
            <a href="${pageContext.request.contextPath}/customer/history" class="nav-item">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M12 8v4l3 3"></path><circle cx="12" cy="12" r="9"></circle></svg>
                History
            </a>
            <a href="${pageContext.request.contextPath}/customer/analytics" class="nav-item active">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><line x1="18" y1="20" x2="18" y2="10"></line><line x1="12" y1="20" x2="12" y2="4"></line><line x1="6" y1="20" x2="6" y2="14"></line></svg>
                Analytics
            </a>
            <a href="${pageContext.request.contextPath}/customer/settings" class="nav-item">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="3"></circle><path d="M19.4 15a1.65 1.65 0 0 0 .33 1.82l.06.06a2 2 0 0 1 0 2.83 2 2 0 0 1-2.83 0l-.06-.06a1.65 1.65 0 0 0-1.82-.33 1.65 1.65 0 0 0-1 1.51V21a2 2 0 0 1-2 2 2 2 0 0 1-2-2v-.09A1.65 1.65 0 0 0 9 19.4a1.65 1.65 0 0 0-1.82.33l-.06.06a2 2 0 0 1-2.83 0 2 2 0 0 1 0-2.83l.06-.06a1.65 1.65 0 0 0 .33-1.82 1.65 1.65 0 0 0-1.51-1H3a2 2 0 0 1-2-2 2 2 0 0 1 2-2h.09A1.65 1.65 0 0 0 4.6 9a1.65 1.65 0 0 0-.33-1.82l-.06-.06a2 2 0 0 1 0-2.83 2 2 0 0 1 2.83 0l.06.06a1.65 1.65 0 0 0 1.82.33H9a1.65 1.65 0 0 0 1-1.51V3a2 2 0 0 1 2-2 2 2 0 0 1 2 2v.09a1.65 1.65 0 0 0 1 1.51 1.65 1.65 0 0 0 1.82-.33l.06-.06a2 2 0 0 1 2.83 0 2 2 0 0 1 0 2.83l-.06.06a1.65 1.65 0 0 0-.33 1.82V9a1.65 1.65 0 0 0 1.51 1H21a2 2 0 0 1 2 2 2 2 0 0 1-2 2h-.09a1.65 1.65 0 0 0-1.51 1z"></path></svg>
                Settings
            </a>
        </nav>

        <div class="sidebar-footer">
            <div class="user-profile-badge">
                <div class="user-avatar">
                    <c:choose>
                        <c:when test="${not empty sessionScope.full_name}">${sessionScope.full_name.substring(0,1)}</c:when>
                        <c:otherwise>U</c:otherwise>
                    </c:choose>
                </div>
                <div class="user-info">
                    <span class="user-name"><c:out value="${sessionScope.full_name}" default="User" /></span>
                    <span class="user-role"><c:out value="${sessionScope.role}" default="Customer" /></span>
                </div>
            </div>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary" style="width: 100%; padding: 0.6rem;">🚪 Sign Out</a>
        </div>
    </aside>

    <!-- Main Content -->
    <div class="main-content">
        <header class="top-header">
            <div class="header-welcome">
                <h2>📈 Financial Analytics & Insights</h2>
                <p>Track real spending patterns, savings rate, and cash flow calculated from database transactions.</p>
            </div>
        </header>

        <main class="container">
            <div class="stats-grid">
                <div class="glass-card">
                    <span style="font-size: 0.85rem; color: var(--text-muted); text-transform: uppercase;">Total Expenses</span>
                    <h2 style="font-size: 2rem; margin-top: 0.4rem; color: #fca5a5;">
                        ₹<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${totalExpenses != null ? totalExpenses : 0.00}" />
                    </h2>
                    <span class="trend-badge down">Calculated Outflow</span>
                </div>
                <div class="glass-card">
                    <span style="font-size: 0.85rem; color: var(--text-muted); text-transform: uppercase;">Savings Rate</span>
                    <h2 style="font-size: 2rem; margin-top: 0.4rem; color: var(--accent);">
                        <c:out value="${savingsRate != null ? savingsRate : '0.0'}" />%
                    </h2>
                    <span class="trend-badge up">DB Calculated</span>
                </div>
                <div class="glass-card">
                    <span style="font-size: 0.85rem; color: var(--text-muted); text-transform: uppercase;">Top Spending Category</span>
                    <h2 style="font-size: 2rem; margin-top: 0.4rem; color: var(--primary-light);">
                        <c:out value="${topCategory != null ? topCategory : 'None'}" />
                    </h2>
                    <span style="font-size: 0.8rem; color: var(--text-dim);">Most frequent outgoing type</span>
                </div>
            </div>

            <div class="glass-card">
                <h3>Monthly Spending Trend</h3>
                <p>Visual representation of your outgoing transactions grouped by month.</p>

                <c:choose>
                    <c:when test="${not empty monthlySpending}">
                        <div class="chart-container" style="height: 280px;">
                            <c:forEach items="${monthlySpending}" var="m">
                                <div class="chart-bar-group">
                                    <span class="chart-tooltip">₹<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${m.totalAmount}" /></span>
                                    <div class="chart-bar-wrapper">
                                        <div class="chart-bar accent" data-height="75%"></div>
                                    </div>
                                    <span class="chart-label"><c:out value="${m.monthName}" /></span>
                                </div>
                            </c:forEach>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div style="padding: 3.5rem 1.5rem; text-align: center; color: var(--text-muted); background: rgba(15, 23, 42, 0.4); border-radius: var(--radius-sm); margin-top: 1.25rem;">
                            📊 Insufficient data to display monthly spending graph. Complete transactions to see your real-time analytics chart.
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </main>

        <footer>
            <p>&copy; 2026 PayFlow Financial Inc. | Secure Digital Wallet & Payments Platform</p>
        </footer>
    </div>

</div>

<script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>
