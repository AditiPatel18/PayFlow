<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Application Error | PayFlow</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600;700&display=swap" rel="stylesheet">
</head>
<body>
    <header class="navbar">
        <div class="brand-logo">PayFlow</div>
    </header>

    <main class="container" style="display: flex; align-items: center; justify-content: center;">
        <div class="glass-card" style="text-align: center; max-width: 550px; width: 100%;">
            <div style="font-size: 3.5rem; font-weight: 800; color: var(--warning);">⚠️</div>
            <h2>Unexpected Application Event</h2>
            <p>PayFlow encountered an issue while completing your operation.</p>

            <% if (exception != null) { %>
                <div class="alert alert-danger" style="text-align: left; margin-top: 1.5rem; font-family: monospace; font-size: 0.85rem;">
                    <%= exception.getClass().getName() %>: <%= exception.getMessage() != null ? exception.getMessage() : "No details provided" %>
                </div>
            <% } %>

            <div style="margin-top: 2rem;">
                <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-primary">Return Home</a>
            </div>
        </div>
    </main>

    <footer>
        <p>&copy; 2026 PayFlow Inc. All rights reserved.</p>
    </footer>
</body>
</html>
