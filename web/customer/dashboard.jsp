<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Customer Dashboard | PayFlow</title>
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
            <a href="${pageContext.request.contextPath}/customer/dashboard" class="nav-item active">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <rect x="3" y="3" width="7" height="7"></rect>
                    <rect x="14" y="3" width="7" height="7"></rect>
                    <rect x="14" y="14" width="7" height="7"></rect>
                    <rect x="3" y="14" width="7" height="7"></rect>
                </svg>
                Dashboard
            </a>
            <a href="${pageContext.request.contextPath}/customer/wallet" class="nav-item">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <rect x="2" y="5" width="20" height="14" rx="2"></rect>
                    <line x1="2" y1="10" x2="22" y2="10"></line>
                </svg>
                Wallet
            </a>
            <a href="${pageContext.request.contextPath}/customer/transfer" class="nav-item">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <line x1="22" y1="2" x2="11" y2="13"></line>
                    <polygon points="22 2 15 22 11 13 2 9 22 2"></polygon>
                </svg>
                Transfer
            </a>
            <a href="${pageContext.request.contextPath}/customer/history" class="nav-item">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <path d="M12 8v4l3 3"></path>
                    <circle cx="12" cy="12" r="9"></circle>
                </svg>
                History
            </a>
            <a href="${pageContext.request.contextPath}/customer/analytics" class="nav-item">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <line x1="18" y1="20" x2="18" y2="10"></line>
                    <line x1="12" y1="20" x2="12" y2="4"></line>
                    <line x1="6" y1="20" x2="6" y2="14"></line>
                </svg>
                Analytics
            </a>
            <a href="${pageContext.request.contextPath}/customer/settings" class="nav-item">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <circle cx="12" cy="12" r="3"></circle>
                    <path d="M19.4 15a1.65 1.65 0 0 0 .33 1.82l.06.06a2 2 0 0 1 0 2.83 2 2 0 0 1-2.83 0l-.06-.06a1.65 1.65 0 0 0-1.82-.33 1.65 1.65 0 0 0-1 1.51V21a2 2 0 0 1-2 2 2 2 0 0 1-2-2v-.09A1.65 1.65 0 0 0 9 19.4a1.65 1.65 0 0 0-1.82.33l-.06.06a2 2 0 0 1-2.83 0 2 2 0 0 1 0-2.83l.06-.06a1.65 1.65 0 0 0 .33-1.82 1.65 1.65 0 0 0-1.51-1H3a2 2 0 0 1-2-2 2 2 0 0 1 2-2h.09A1.65 1.65 0 0 0 4.6 9a1.65 1.65 0 0 0-.33-1.82l-.06-.06a2 2 0 0 1 0-2.83 2 2 0 0 1 2.83 0l.06.06a1.65 1.65 0 0 0 1.82.33H9a1.65 1.65 0 0 0 1-1.51V3a2 2 0 0 1 2-2 2 2 0 0 1 2 2v.09a1.65 1.65 0 0 0 1 1.51 1.65 1.65 0 0 0 1.82-.33l.06-.06a2 2 0 0 1 2.83 0 2 2 0 0 1 0 2.83l-.06.06a1.65 1.65 0 0 0-.33 1.82V9a1.65 1.65 0 0 0 1.51 1H21a2 2 0 0 1 2 2 2 2 0 0 1-2 2h-.09a1.65 1.65 0 0 0-1.51 1z"></path>
                </svg>
                Settings
            </a>
        </nav>

        <div class="sidebar-footer">
            <div class="user-profile-badge">
                <div class="user-avatar">
                    <c:choose>
                        <c:when test="${not empty sessionScope.full_name}">
                            ${sessionScope.full_name.substring(0,1)}
                        </c:when>
                        <c:otherwise>U</c:otherwise>
                    </c:choose>
                </div>
                <div class="user-info">
                    <span class="user-name">
                        <c:out value="${sessionScope.full_name}" default="User" />
                    </span>
                    <span class="user-role"><c:out value="${sessionScope.role}" default="Customer" /></span>
                </div>
            </div>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary" style="width: 100%; padding: 0.6rem;">
                🚪 Sign Out
            </a>
        </div>
    </aside>

    <!-- Main Content -->
    <div class="main-content">
        
        <!-- Top Sticky Header -->
        <header class="top-header">
            <div class="header-welcome">
                <h2>Welcome <c:out value="${sessionScope.full_name}" default="User" /></h2>
                <p>Real-time financial overview and digital wallet dashboard.</p>
            </div>
            <div class="header-actions">
                <span style="font-size: 0.85rem; color: var(--text-muted); background: rgba(30, 41, 59, 0.6); padding: 0.4rem 0.85rem; border-radius: 20px; border: 1px solid var(--border-glass);">
                    📅 <fmt:formatDate value="<%= new java.util.Date() %>" pattern="MMM dd, yyyy" />
                </span>
            </div>
        </header>

        <!-- Container -->
        <main class="container">

            <!-- Banner Notifications -->
            <c:if test="${param.success eq 'transfer'}">
                <div class="alert alert-info" style="background: rgba(16, 185, 129, 0.15); border-color: rgba(16, 185, 129, 0.3); color: #6ee7b7;">
                    ✅ Money transfer completed successfully!
                </div>
            </c:if>
            <c:if test="${param.success eq 'add'}">
                <div class="alert alert-info" style="background: rgba(16, 185, 129, 0.15); border-color: rgba(16, 185, 129, 0.3); color: #6ee7b7;">
                    ✅ Deposit of funds successful!
                </div>
            </c:if>
            <c:if test="${param.success eq 'withdraw'}">
                <div class="alert alert-info" style="background: rgba(16, 185, 129, 0.15); border-color: rgba(16, 185, 129, 0.3); color: #6ee7b7;">
                    ✅ Withdrawal processed successfully!
                </div>
            </c:if>
            <c:if test="${not empty walletError}">
                <div class="alert alert-danger">
                    ⚠️ <c:out value="${walletError}" />
                </div>
            </c:if>

            <!-- Top Cards Row / Stats Grid -->
            <div class="stats-grid">
                
                <!-- Main Wallet Balance Card (Real Database Balance) -->
                <div class="glass-card stat-card-wallet">
                    <div style="display: flex; justify-content: space-between; align-items: center;">
                        <span style="font-size: 0.9rem; font-weight: 600; color: var(--text-muted); text-transform: uppercase; letter-spacing: 0.05em;">Wallet</span>
                        <span class="trend-badge up">Live DB</span>
                    </div>
                    <div class="balance-val">
                        ₹<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${wallet.balance != null ? wallet.balance : 0.00}" />
                    </div>
                    <div style="font-size: 0.825rem; color: var(--text-muted);">
                        Available digital balance (Real-time DB)
                    </div>
                </div>

                <!-- Total Income Stat Card (Calculated from DB) -->
                <div class="glass-card">
                    <div style="display: flex; justify-content: space-between; align-items: center;">
                        <span style="font-size: 0.85rem; font-weight: 600; color: var(--text-muted); text-transform: uppercase;">Total Income</span>
                        <span class="trend-badge up">Incoming</span>
                    </div>
                    <h2 style="font-size: 2rem; margin: 0.4rem 0; color: #6ee7b7;">
                        ₹<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${totalIncome != null ? totalIncome : 0.00}" />
                    </h2>
                    <div style="font-size: 0.825rem; color: var(--text-dim);">Total received from deposits & transfers</div>
                </div>

                <!-- Monthly Expenses Stat Card (Calculated from DB) -->
                <div class="glass-card">
                    <div style="display: flex; justify-content: space-between; align-items: center;">
                        <span style="font-size: 0.85rem; font-weight: 600; color: var(--text-muted); text-transform: uppercase;">Monthly Expenses</span>
                        <span class="trend-badge down">Outgoing</span>
                    </div>
                    <h2 style="font-size: 2rem; margin: 0.4rem 0; color: #fca5a5;">
                        ₹<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${totalExpenses != null ? totalExpenses : 0.00}" />
                    </h2>
                    <div style="font-size: 0.825rem; color: var(--text-dim);">Total outgoings (P2P & Withdrawals)</div>
                </div>

            </div>

            <!-- Middle Section: Monthly Spending Chart & Quick Actions -->
            <div class="dashboard-grid">

                <!-- Monthly Spending Chart (Real Database Grouped Data) -->
                <div class="glass-card">
                    <div style="display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 0.75rem;">
                        <div>
                            <h3 style="font-size: 1.25rem;">Monthly Spending</h3>
                            <p style="font-size: 0.85rem; margin-bottom: 0;">Grouped outgoing transaction analytics</p>
                        </div>
                        <span style="font-size: 0.825rem; color: var(--text-muted); background: rgba(15, 23, 42, 0.6); padding: 0.35rem 0.75rem; border-radius: 12px; border: 1px solid var(--border-glass);">
                            Total Spent: <strong style="color: var(--text-main);">₹<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${totalExpenses != null ? totalExpenses : 0.00}" /></strong>
                        </span>
                    </div>

                    <c:choose>
                        <c:when test="${not empty monthlySpending}">
                            <!-- Dynamic Visual Bar Chart from DB -->
                            <div class="chart-container">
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
                            <!-- Empty State when insufficient transaction data exists -->
                            <div style="padding: 3rem 1.5rem; text-align: center; color: var(--text-muted); background: rgba(15, 23, 42, 0.4); border-radius: var(--radius-sm); margin-top: 1.25rem;">
                                📊 No monthly spending data available yet. Make transfers or withdrawals to populate your financial graph.
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>

                <!-- Quick Actions Card -->
                <div class="glass-card">
                    <h3 style="font-size: 1.25rem;">Quick Actions</h3>
                    <p style="font-size: 0.85rem; margin-bottom: 0;">Instant financial operations</p>

                    <div class="quick-actions-grid">
                        <!-- Add Money Action -->
                        <div class="quick-action-btn" onclick="openModal('addMoneyModal')">
                            <div class="quick-action-left">
                                <div class="quick-action-icon icon-add">➕</div>
                                <div>
                                    <div>Add Money</div>
                                    <div style="font-size: 0.75rem; color: var(--text-muted); font-weight: 400;">Deposit to wallet</div>
                                </div>
                            </div>
                            <span>→</span>
                        </div>

                        <!-- Transfer Action -->
                        <div class="quick-action-btn" onclick="openModal('transferModal')">
                            <div class="quick-action-left">
                                <div class="quick-action-icon icon-transfer">💸</div>
                                <div>
                                    <div>Transfer</div>
                                    <div style="font-size: 0.75rem; color: var(--text-muted); font-weight: 400;">Send money to peer</div>
                                </div>
                            </div>
                            <span>→</span>
                        </div>

                        <!-- Withdraw Action -->
                        <div class="quick-action-btn" onclick="openModal('withdrawModal')">
                            <div class="quick-action-left">
                                <div class="quick-action-icon icon-withdraw">🏦</div>
                                <div>
                                    <div>Withdraw</div>
                                    <div style="font-size: 0.75rem; color: var(--text-muted); font-weight: 400;">Payout to external bank</div>
                                </div>
                            </div>
                            <span>→</span>
                        </div>
                    </div>
                </div>

            </div>

            <!-- Recent Transactions Table (Real Database Items) -->
            <div class="glass-card">
                <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 1rem;">
                    <div>
                        <h3 style="font-size: 1.25rem;">Recent Transactions</h3>
                        <p style="font-size: 0.85rem; margin-bottom: 0;">Your latest wallet and P2P transaction history</p>
                    </div>
                    <a href="${pageContext.request.contextPath}/customer/history" class="btn btn-secondary" style="padding: 0.4rem 0.9rem; font-size: 0.85rem;">
                        View All
                    </a>
                </div>

                <div class="table-responsive">
                    <table class="custom-table">
                        <thead>
                            <tr>
                                <th>Transaction</th>
                                <th>Type</th>
                                <th>Amount</th>
                                <th>Status</th>
                                <th>Date & Time</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:choose>
                                <c:when test="${not empty transactions}">
                                    <c:forEach var="txn" items="${transactions}">
                                        <tr>
                                            <td>
                                                <div style="display: flex; align-items: center; gap: 0.75rem;">
                                                    <div style="width: 34px; height: 34px; border-radius: 50%; background: rgba(255, 255, 255, 0.05); display: flex; align-items: center; justify-content: center; font-size: 0.9rem;">
                                                        <c:choose>
                                                            <c:when test="${txn.transactionType eq 'ADD_MONEY'}">📥</c:when>
                                                            <c:when test="${txn.transactionType eq 'WITHDRAW'}">📤</c:when>
                                                            <c:otherwise>🔄</c:otherwise>
                                                        </c:choose>
                                                    </div>
                                                    <div>
                                                        <div style="font-weight: 600; color: var(--text-main);">
                                                            <c:out value="${txn.remarks}" default="Transaction #${txn.transactionId}" />
                                                        </div>
                                                        <div style="font-size: 0.75rem; color: var(--text-dim);">Ref ID: #${txn.transactionId}</div>
                                                    </div>
                                                </div>
                                            </td>
                                            <td>
                                                <span style="font-size: 0.85rem; color: var(--text-muted); font-weight: 500;">
                                                    <c:out value="${txn.transactionType}" />
                                                </span>
                                            </td>
                                            <td>
                                                <span style="font-weight: 700; font-size: 0.95rem; color: ${txn.transactionType eq 'ADD_MONEY' ? '#10b981' : '#ef4444'};">
                                                    <c:choose>
                                                        <c:when test="${txn.transactionType eq 'ADD_MONEY'}">+</c:when>
                                                        <c:otherwise>-</c:otherwise>
                                                    </c:choose>
                                                    ₹<fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${txn.amount}" />
                                                </span>
                                            </td>
                                            <td>
                                                <span class="status-badge status-success">
                                                    <c:out value="${txn.status}" default="SUCCESS" />
                                                </span>
                                            </td>
                                            <td style="color: var(--text-dim); font-size: 0.825rem;">
                                                <fmt:formatDate value="${txn.createdAt}" pattern="MMM dd, yyyy HH:mm" />
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </c:when>
                                <c:otherwise>
                                    <tr>
                                        <td colspan="5" style="text-align: center; color: var(--text-muted); padding: 2.5rem;">
                                            📜 No transaction records found in database. Use Quick Actions above to deposit or transfer funds.
                                        </td>
                                    </tr>
                                </c:otherwise>
                            </c:choose>
                        </tbody>
                    </table>
                </div>
            </div>

        </main>

        <!-- Footer -->
        <footer>
            <p>&copy; 2026 PayFlow Financial Inc. | Secure Digital Wallet & Payments Platform</p>
        </footer>

    </div>

</div>

<!-- Modal 1: Add Money -->
<div class="modal-overlay" id="addMoneyModal">
    <div class="modal-box">
        <div class="modal-header">
            <h3>➕ Add Money to Wallet</h3>
            <button class="modal-close-btn" onclick="closeModal('addMoneyModal')">&times;</button>
        </div>
        <form action="${pageContext.request.contextPath}/customer/wallet/add-money" method="post">
            <div class="form-group">
                <label class="form-label" for="modalAddAmount">Amount (₹)</label>
                <input type="number" step="0.01" min="1" id="modalAddAmount" name="amount" class="form-input" required placeholder="100.00">
            </div>
            <div style="display: flex; gap: 0.5rem; margin-bottom: 1.25rem;">
                <button class="btn btn-secondary preset-btn" data-target="modalAddAmount" data-amount="500" style="padding: 0.35rem 0.75rem; font-size: 0.8rem;">+₹500</button>
                <button class="btn btn-secondary preset-btn" data-target="modalAddAmount" data-amount="1000" style="padding: 0.35rem 0.75rem; font-size: 0.8rem;">+₹1,000</button>
                <button class="btn btn-secondary preset-btn" data-target="modalAddAmount" data-amount="5000" style="padding: 0.35rem 0.75rem; font-size: 0.8rem;">+₹5,000</button>
            </div>
            <div class="form-group">
                <label class="form-label" for="modalAddRemarks">Remarks / Source</label>
                <input type="text" id="modalAddRemarks" name="remarks" class="form-input" placeholder="Bank deposit, salary, etc.">
            </div>
            <div style="display: flex; gap: 0.75rem; justify-content: flex-end; margin-top: 1.5rem;">
                <button type="button" class="btn btn-secondary" onclick="closeModal('addMoneyModal')">Cancel</button>
                <button type="submit" class="btn btn-primary">Confirm Deposit</button>
            </div>
        </form>
    </div>
</div>

<!-- Modal 2: Transfer -->
<div class="modal-overlay" id="transferModal">
    <div class="modal-box">
        <div class="modal-header">
            <h3>💸 Transfer Funds</h3>
            <button class="modal-close-btn" onclick="closeModal('transferModal')">&times;</button>
        </div>
        <form action="${pageContext.request.contextPath}/customer/transfer/process" method="post">
            <div class="form-group">
                <label class="form-label" for="modalReceiverEmail">Recipient Email Address</label>
                <input type="email" id="modalReceiverEmail" name="receiverEmail" class="form-input" required placeholder="recipient@example.com">
            </div>
            <div class="form-group">
                <label class="form-label" for="modalTransferAmount">Amount (₹)</label>
                <input type="number" step="0.01" min="1" id="modalTransferAmount" name="amount" class="form-input" required placeholder="500.00">
            </div>
            <div class="form-group">
                <label class="form-label" for="modalTransferRemarks">Notes / Purpose</label>
                <input type="text" id="modalTransferRemarks" name="remarks" class="form-input" placeholder="Dinner split, rent, etc.">
            </div>
            <div style="display: flex; gap: 0.75rem; justify-content: flex-end; margin-top: 1.5rem;">
                <button type="button" class="btn btn-secondary" onclick="closeModal('transferModal')">Cancel</button>
                <button type="submit" class="btn btn-primary">Send Payment</button>
            </div>
        </form>
    </div>
</div>

<!-- Modal 3: Withdraw -->
<div class="modal-overlay" id="withdrawModal">
    <div class="modal-box">
        <div class="modal-header">
            <h3>🏦 Withdraw Money</h3>
            <button class="modal-close-btn" onclick="closeModal('withdrawModal')">&times;</button>
        </div>
        <form action="${pageContext.request.contextPath}/customer/wallet/withdraw" method="post">
            <div class="form-group">
                <label class="form-label" for="modalWithdrawAmount">Amount (₹)</label>
                <input type="number" step="0.01" min="1" id="modalWithdrawAmount" name="amount" class="form-input" required placeholder="1000.00">
            </div>
            <div class="form-group">
                <label class="form-label" for="modalWithdrawRemarks">Destination Account / Note</label>
                <input type="text" id="modalWithdrawRemarks" name="remarks" class="form-input" placeholder="Linked Bank Account">
            </div>
            <div style="display: flex; gap: 0.75rem; justify-content: flex-end; margin-top: 1.5rem;">
                <button type="button" class="btn btn-secondary" onclick="closeModal('withdrawModal')">Cancel</button>
                <button type="submit" class="btn btn-secondary" style="background: var(--danger); border-color: transparent;">Withdraw</button>
            </div>
        </form>
    </div>
</div>

<script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>
