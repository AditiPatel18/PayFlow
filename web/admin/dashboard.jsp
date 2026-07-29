<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Administrator Dashboard | PayFlow</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">
</head>
<body>

    <!-- Header Navigation -->
    <header class="navbar">
        <div class="brand-logo">
            <svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
                <path d="M12 2v20M17 5H9.5a3.5 3.5 0 0 0 0 7h5a3.5 3.5 0 0 1 0 7H6"></path>
            </svg>
            PayFlow Admin
        </div>
        <nav class="nav-links">
            <span style="color: var(--text-muted); font-size: 0.9rem;">
                🛡️ Admin: <strong style="color: var(--text-main);"><c:out value="${sessionScope.full_name}" /></strong>
            </span>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary">Sign Out</a>
        </nav>
    </header>

    <!-- Main Container -->
    <main class="container">
        
        <!-- Welcome Hero Banner -->
        <div class="glass-card" style="margin-bottom: 2rem; background: linear-gradient(135deg, rgba(30, 41, 59, 0.9) 0%, rgba(239, 68, 68, 0.15) 100%);">
            <div style="display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 1rem;">
                <div>
                    <h2>System Administrator Console</h2>
                    <p style="margin-bottom: 0;">Welcome, <c:out value="${sessionScope.full_name}" /> (<c:out value="${sessionScope.email}" />)</p>
                </div>
                <div>
                    <span style="display: inline-block; padding: 0.4rem 1rem; background: rgba(239, 68, 68, 0.15); border: 1px solid rgba(239, 68, 68, 0.3); color: #fca5a5; border-radius: 20px; font-size: 0.85rem; font-weight: 600;">
                        Role: <c:out value="${sessionScope.role}" />
                    </span>
                </div>
            </div>
        </div>

        <!-- System Overview Grid -->
        <div class="grid-2">
            <div class="glass-card">
                <h3>🛡️ Administrator Profile</h3>
                <div style="display: flex; flex-direction: column; gap: 1rem; margin-top: 1.25rem;">
                    <div style="display: flex; justify-content: space-between; border-bottom: 1px solid var(--border-glass); padding-bottom: 0.75rem;">
                        <span style="color: var(--text-muted);">Admin ID</span>
                        <strong>#<c:out value="${sessionScope.user_id}" /></strong>
                    </div>
                    <div style="display: flex; justify-content: space-between; border-bottom: 1px solid var(--border-glass); padding-bottom: 0.75rem;">
                        <span style="color: var(--text-muted);">Full Name</span>
                        <strong><c:out value="${sessionScope.full_name}" /></strong>
                    </div>
                    <div style="display: flex; justify-content: space-between; border-bottom: 1px solid var(--border-glass); padding-bottom: 0.75rem;">
                        <span style="color: var(--text-muted);">Email Address</span>
                        <strong><c:out value="${sessionScope.email}" /></strong>
                    </div>
                    <div style="display: flex; justify-content: space-between;">
                        <span style="color: var(--text-muted);">Access Level</span>
                        <strong style="color: var(--danger);"><c:out value="${sessionScope.role}" /></strong>
                    </div>
                </div>
            </div>

            <div class="glass-card">
                <h3>📊 Platform Management</h3>
                <p>System monitoring, fraud alerts, and user account management modules will be integrated in subsequent phases.</p>
                <div style="padding: 1.5rem; background: rgba(15, 23, 42, 0.5); border-radius: var(--radius-sm); border: 1px dashed var(--border-glass); text-align: center; margin-top: 1.25rem;">
                    <span style="font-size: 0.9rem; color: var(--text-muted);">System Security Status</span>
                    <h3 style="color: var(--accent); margin-top: 0.5rem; margin-bottom: 0;">Active & Secure</h3>
                </div>
            </div>
        </div>

    </main>

    <!-- Footer -->
    <footer>
        <p>&copy; 2026 PayFlow Inc. Administration Portal</p>
    </footer>

    <script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>
