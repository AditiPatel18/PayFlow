<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Wallet Management | PayFlow</title>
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
            <a href="${pageContext.request.contextPath}/customer/wallet" class="nav-item active">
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
            <a href="${pageContext.request.contextPath}/customer/analytics" class="nav-item">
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
                <h2>💳 Wallet Management</h2>
                <p>Add funds, withdraw money, and manage digital balance.</p>
            </div>
        </header>

        <main class="container">
            <!-- Banner Alerts -->
            <c:if test="${param.success eq 'add'}">
                <div class="alert alert-info" style="background: rgba(16, 185, 129, 0.15); border-color: rgba(16, 185, 129, 0.3); color: #6ee7b7;">
                    ✅ Deposit successful! Money has been added to your wallet.
                </div>
            </c:if>
            <c:if test="${param.success eq 'withdraw'}">
                <div class="alert alert-info" style="background: rgba(16, 185, 129, 0.15); border-color: rgba(16, 185, 129, 0.3); color: #6ee7b7;">
                    ✅ Withdrawal successful! Money has been deducted from your wallet.
                </div>
            </c:if>
            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    ⚠️ <c:out value="${error}" />
                </div>
            </c:if>

            <!-- Balance Header Card -->
            <div class="glass-card stat-card-wallet" style="margin-bottom: 2rem;">
                <div style="display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 1.5rem;">
                    <div>
                        <span style="font-size: 0.9rem; color: var(--text-muted); font-weight: 600; text-transform: uppercase; letter-spacing: 0.05em;">Available Balance</span>
                        <h1 style="font-size: 3rem; color: #ffffff; margin-top: 0.25rem; margin-bottom: 0.25rem;">
                            ₹<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${wallet.balance != null ? wallet.balance : 0.00}" />
                        </h1>
                        <span style="font-size: 0.825rem; color: var(--text-muted);">
                            Wallet ID: #${wallet.walletId} | Last Updated: <fmt:formatDate value="${wallet.updatedAt}" pattern="yyyy-MM-dd HH:mm:ss" />
                        </span>
                    </div>
                    <div style="display: flex; gap: 1rem;">
                        <a href="#addMoneyForm" class="btn btn-primary">➕ Add Money</a>
                        <a href="#withdrawForm" class="btn btn-secondary">➖ Withdraw</a>
                    </div>
                </div>
            </div>

            <!-- Operations Forms Grid -->
            <div class="dashboard-grid" style="margin-bottom: 2rem;">
                <!-- Add Money Card -->
                <div class="glass-card" id="addMoneyForm">
                    <h3>➕ Add Money to Wallet</h3>
                    <p>Instant deposit into your PayFlow account.</p>
                    <form action="${pageContext.request.contextPath}/customer/wallet/add-money" method="post" style="display: flex; flex-direction: column; gap: 1rem; margin-top: 1rem;">
                        <div class="form-group">
                            <label class="form-label" for="addAmount">Amount (₹)</label>
                            <input type="number" step="0.01" min="1" id="addAmount" name="amount" required placeholder="500.00" class="form-input">
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="addRemarks">Remarks / Source</label>
                            <input type="text" id="addRemarks" name="remarks" placeholder="Salary deposit, bank transfer" class="form-input">
                        </div>
                        <button type="submit" class="btn btn-primary" style="width: 100%;">Add Funds</button>
                    </form>
                </div>

                <!-- Withdraw Money Card -->
                <div class="glass-card" id="withdrawForm">
                    <h3>➖ Withdraw Money</h3>
                    <p>Payout to linked external bank account.</p>
                    <form action="${pageContext.request.contextPath}/customer/wallet/withdraw" method="post" style="display: flex; flex-direction: column; gap: 1rem; margin-top: 1rem;">
                        <div class="form-group">
                            <label class="form-label" for="withdrawAmount">Amount (₹)</label>
                            <input type="number" step="0.01" min="1" id="withdrawAmount" name="amount" required placeholder="1000.00" class="form-input">
                        </div>
                        <div class="form-group">
                            <label class="form-label" for="withdrawRemarks">Destination / Note</label>
                            <input type="text" id="withdrawRemarks" name="remarks" placeholder="Atm withdrawal, linked bank" class="form-input">
                        </div>
                        <button type="submit" class="btn btn-secondary" style="width: 100%;">Withdraw Funds</button>
                    </form>
                </div>
            </div>

            <!-- Recent Transactions Table (Feature F) -->
            <div class="glass-card">
                <h3>📜 Wallet Transactions</h3>
                <p style="font-size: 0.85rem; color: var(--text-muted); margin-bottom: 1.25rem;">Search and filter your wallet transactions.</p>

                <!-- Search & Filter Controls Form (Feature F) -->
                <form action="${pageContext.request.contextPath}/customer/wallet" method="get" style="margin-bottom: 1.5rem; display: flex; flex-direction: column; gap: 1rem;">
                    <div style="display: flex; gap: 0.75rem; flex-wrap: wrap;">
                        <input type="text" name="keyword" value="<c:out value='${keyword}' />" placeholder="Search by Txn ID, remarks, or type..." class="form-input" style="flex: 1; min-width: 240px;">
                        <button type="submit" class="btn btn-primary" style="padding: 0.6rem 1.25rem;">🔍 Search</button>
                        <a href="${pageContext.request.contextPath}/customer/wallet" class="btn btn-secondary" style="padding: 0.6rem 1rem; text-decoration: none;">Reset</a>
                    </div>

                    <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(130px, 1fr)); gap: 0.75rem;">
                        <div>
                            <label style="font-size: 0.75rem; color: var(--text-muted); display: block; margin-bottom: 0.25rem;">Type</label>
                            <select name="type" class="form-input" style="padding: 0.45rem;">
                                <option value="ALL" ${type eq 'ALL' or empty type ? 'selected' : ''}>All Types</option>
                                <option value="ADD_MONEY" ${type eq 'ADD_MONEY' ? 'selected' : ''}>Add Money</option>
                                <option value="WITHDRAW" ${type eq 'WITHDRAW' ? 'selected' : ''}>Withdraw</option>
                                <option value="TRANSFER_SENT" ${type eq 'TRANSFER_SENT' ? 'selected' : ''}>Transfer Sent</option>
                                <option value="TRANSFER_RECEIVED" ${type eq 'TRANSFER_RECEIVED' ? 'selected' : ''}>Transfer Received</option>
                            </select>
                        </div>

                        <div>
                            <label style="font-size: 0.75rem; color: var(--text-muted); display: block; margin-bottom: 0.25rem;">Status</label>
                            <select name="status" class="form-input" style="padding: 0.45rem;">
                                <option value="ALL" ${status eq 'ALL' or empty status ? 'selected' : ''}>All Statuses</option>
                                <option value="SUCCESS" ${status eq 'SUCCESS' ? 'selected' : ''}>Success</option>
                                <option value="FAILED" ${status eq 'FAILED' ? 'selected' : ''}>Failed</option>
                                <option value="PENDING" ${status eq 'PENDING' ? 'selected' : ''}>Pending</option>
                            </select>
                        </div>

                        <div>
                            <label style="font-size: 0.75rem; color: var(--text-muted); display: block; margin-bottom: 0.25rem;">Sort By</label>
                            <select name="sort" class="form-input" style="padding: 0.45rem;">
                                <option value="NEWEST" ${sort eq 'NEWEST' or empty sort ? 'selected' : ''}>Newest First</option>
                                <option value="OLDEST" ${sort eq 'OLDEST' ? 'selected' : ''}>Oldest First</option>
                                <option value="HIGHEST" ${sort eq 'HIGHEST' ? 'selected' : ''}>Highest Amount</option>
                                <option value="LOWEST" ${sort eq 'LOWEST' ? 'selected' : ''}>Lowest Amount</option>
                            </select>
                        </div>
                    </div>
                </form>

                <div class="table-responsive">
                    <table class="custom-table">
                        <thead>
                            <tr>
                                <th>Txn ID</th>
                                <th>Type</th>
                                <th>Amount</th>
                                <th>Status</th>
                                <th>Remarks</th>
                                <th>Date</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:choose>
                                <c:when test="${not empty transactions}">
                                    <c:forEach var="txn" items="${transactions}">
                                        <tr>
                                            <td style="font-weight: 600;">#<c:out value="${txn.transactionId}" /></td>
                                            <td><c:out value="${txn.transactionType}" /></td>
                                            <td style="font-weight: 700; color: ${txn.transactionType eq 'ADD_MONEY' ? '#10b981' : '#ef4444'};">
                                                <c:choose>
                                                    <c:when test="${txn.transactionType eq 'ADD_MONEY'}">+</c:when>
                                                    <c:otherwise>-</c:otherwise>
                                                </c:choose>
                                                ₹<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${txn.amount}" />
                                            </td>
                                            <td><span class="status-badge status-success"><c:out value="${txn.status}" /></span></td>
                                            <td style="color: var(--text-muted);"><c:out value="${txn.remarks}" /></td>
                                            <td style="color: var(--text-dim);"><fmt:formatDate value="${txn.createdAt}" pattern="yyyy-MM-dd HH:mm" /></td>
                                        </tr>
                                    </c:forEach>
                                </c:when>
                                <c:otherwise>
                                    <tr><td colspan="6" style="text-align: center; color: var(--text-muted); padding: 2.5rem;">No matching transactions found.</td></tr>
                                </c:otherwise>
                            </c:choose>
                        </tbody>
                    </table>
                </div>

                <!-- Pagination Bar (Feature F) -->
                <c:if test="${not empty searchResult and searchResult.totalPages > 1}">
                    <div style="display: flex; justify-content: space-between; align-items: center; margin-top: 1.25rem; flex-wrap: wrap; gap: 0.75rem;">
                        <span style="font-size: 0.85rem; color: var(--text-muted);">
                            Showing page ${searchResult.currentPage} of ${searchResult.totalPages} (${searchResult.totalRecords} total records)
                        </span>
                        <div style="display: flex; gap: 0.35rem; align-items: center;">
                            <c:if test="${searchResult.hasPrevious}">
                                <a href="?keyword=${param.keyword}&type=${param.type}&status=${param.status}&sort=${param.sort}&page=${searchResult.currentPage - 1}" class="btn btn-secondary" style="padding: 0.35rem 0.75rem; font-size: 0.85rem;">&laquo; Previous</a>
                            </c:if>
                            <c:forEach var="p" begin="1" end="${searchResult.totalPages}">
                                <a href="?keyword=${param.keyword}&type=${param.type}&status=${param.status}&sort=${param.sort}&page=${p}" class="btn ${p eq searchResult.currentPage ? 'btn-primary' : 'btn-secondary'}" style="padding: 0.35rem 0.65rem; font-size: 0.85rem;">${p}</a>
                            </c:forEach>
                            <c:if test="${searchResult.hasNext}">
                                <a href="?keyword=${param.keyword}&type=${param.type}&status=${param.status}&sort=${param.sort}&page=${searchResult.currentPage + 1}" class="btn btn-secondary" style="padding: 0.35rem 0.75rem; font-size: 0.85rem;">Next &raquo;</a>
                            </c:if>
                        </div>
                    </div>
                </c:if>
            </div>
        </main>

        <footer>
            <p>&copy; 2026 PayFlow Financial Inc. | Secure Digital Wallet & Payments Platform</p>
        </footer>
    </div>

</div>

</body>
</html>
