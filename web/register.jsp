<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Customer Registration | PayFlow</title>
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
            PayFlow
        </div>
        <nav class="nav-links">
            <a href="${pageContext.request.contextPath}/index.jsp" class="nav-link">Home</a>
            <a href="${pageContext.request.contextPath}/login" class="btn btn-secondary">Sign In</a>
        </nav>
    </header>

    <!-- Main Content -->
    <main class="container" style="display: flex; justify-content: center; align-items: center; min-height: 80vh;">
        <div class="glass-card" style="max-width: 480px; width: 100%;">
            
            <div style="text-align: center; margin-bottom: 2rem;">
                <h2>Create Your Account</h2>
                <p style="margin-bottom: 0;">Join PayFlow for fast, secure financial transfers</p>
            </div>

            <!-- Error Message Alert -->
            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    ⚠️ <c:out value="${error}" />
                </div>
            </c:if>

            <!-- Registration Form -->
            <form action="${pageContext.request.contextPath}/register" method="post" style="display: flex; flex-direction: column; gap: 1.25rem;">
                
                <div>
                    <label for="fullName" style="display: block; font-size: 0.875rem; font-weight: 600; color: var(--text-muted); margin-bottom: 0.5rem;">Full Name</label>
                    <input type="text" id="fullName" name="fullName" value="<c:out value="${fullName}" />" required placeholder="John Doe" 
                           style="width: 100%; padding: 0.75rem 1rem; background: rgba(15, 23, 42, 0.6); border: 1px solid var(--border-glass); border-radius: var(--radius-sm); color: white; font-family: inherit; font-size: 0.95rem;">
                </div>

                <div>
                    <label for="email" style="display: block; font-size: 0.875rem; font-weight: 600; color: var(--text-muted); margin-bottom: 0.5rem;">Email Address</label>
                    <input type="email" id="email" name="email" value="<c:out value="${email}" />" required placeholder="john@example.com"
                           style="width: 100%; padding: 0.75rem 1rem; background: rgba(15, 23, 42, 0.6); border: 1px solid var(--border-glass); border-radius: var(--radius-sm); color: white; font-family: inherit; font-size: 0.95rem;">
                </div>

                <div>
                    <label for="phone" style="display: block; font-size: 0.875rem; font-weight: 600; color: var(--text-muted); margin-bottom: 0.5rem;">Phone Number</label>
                    <input type="tel" id="phone" name="phone" value="<c:out value="${phone}" />" placeholder="+1 555-0199"
                           style="width: 100%; padding: 0.75rem 1rem; background: rgba(15, 23, 42, 0.6); border: 1px solid var(--border-glass); border-radius: var(--radius-sm); color: white; font-family: inherit; font-size: 0.95rem;">
                </div>

                <div>
                    <label for="password" style="display: block; font-size: 0.875rem; font-weight: 600; color: var(--text-muted); margin-bottom: 0.5rem;">Password</label>
                    <input type="password" id="password" name="password" required placeholder="••••••••"
                           style="width: 100%; padding: 0.75rem 1rem; background: rgba(15, 23, 42, 0.6); border: 1px solid var(--border-glass); border-radius: var(--radius-sm); color: white; font-family: inherit; font-size: 0.95rem;">
                </div>

                <div>
                    <label for="confirmPassword" style="display: block; font-size: 0.875rem; font-weight: 600; color: var(--text-muted); margin-bottom: 0.5rem;">Confirm Password</label>
                    <input type="password" id="confirmPassword" name="confirmPassword" required placeholder="••••••••"
                           style="width: 100%; padding: 0.75rem 1rem; background: rgba(15, 23, 42, 0.6); border: 1px solid var(--border-glass); border-radius: var(--radius-sm); color: white; font-family: inherit; font-size: 0.95rem;">
                </div>

                <button type="submit" class="btn btn-primary" style="margin-top: 0.5rem; width: 100%;">Create Account</button>
            </form>

            <div style="text-align: center; margin-top: 1.5rem; font-size: 0.875rem; color: var(--text-muted);">
                Already have an account? <a href="${pageContext.request.contextPath}/login" style="color: var(--primary); text-decoration: none; font-weight: 600;">Sign in here</a>
            </div>

        </div>
    </main>

    <!-- Footer -->
    <footer>
        <p>&copy; 2026 PayFlow Inc. All rights reserved.</p>
    </footer>

    <script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>
