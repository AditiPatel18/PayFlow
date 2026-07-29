<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>PayFlow - Enterprise Digital Banking & Payment Platform</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">
</head>
<body>

    <!-- Header Navigation -->
    <header class="navbar">
        <!-- Far Left: Logo & Brand Name -->
        <a href="${pageContext.request.contextPath}/index.jsp" class="brand-logo">
            <svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
                <path d="M12 2v20M17 5H9.5a3.5 3.5 0 0 0 0 7h5a3.5 3.5 0 0 1 0 7H6"></path>
            </svg>
            PayFlow
        </a>

        <!-- Center: Navigation Links -->
        <nav class="nav-links">
            <a href="#hero" class="nav-link">Home</a>
            <a href="#features" class="nav-link">Features</a>
            <a href="#security" class="nav-link">Security</a>
            <a href="#how-it-works" class="nav-link">About</a>
        </nav>

        <!-- Far Right: Auth Buttons -->
        <div class="nav-auth">
            <a href="${pageContext.request.contextPath}/login.jsp" class="btn btn-secondary">Sign In</a>
            <a href="${pageContext.request.contextPath}/register.jsp" class="btn btn-primary">Create Account</a>
        </div>
    </header>

    <!-- Banner Notification if Auth Required -->
    <c:if test="${param.auth eq 'required'}">
        <div style="width: 100%; max-width: 1320px; margin: 1.5rem auto 0 auto; padding: 0 2rem; box-sizing: border-box;">
            <div class="alert alert-danger" style="margin-bottom: 0;">
                🔒 Authentication Required: Please sign in to access protected financial dashboard features.
            </div>
        </div>
    </c:if>

    <!-- Hero Section -->
    <div class="hero-wrapper" id="hero">
        <section class="hero-section">
            <div class="hero-grid">
                
                <!-- Left Column: Heading, Description, CTA Buttons & Trust Indicators -->
                <div>
                    <div class="hero-eyebrow">
                        <span>✨ Next Generation Digital Banking</span>
                    </div>
                    
                    <h1 class="hero-title">
                        Next Generation Digital Banking<br>
                        <span style="display: block; margin-top: 0.2rem; color: #ffffff;">Modern Wallet.</span>
                        <span class="gradient-text">Instant Transfers.</span><br>
                        Enterprise Security.
                    </h1>

                    <p class="hero-subtitle">
                        Experience frictionless financial architecture powered by enterprise-grade JDBC connection safety, real-time P2P settlements, and intelligent spending analytics.
                    </p>

                    <div class="hero-buttons">
                        <a href="${pageContext.request.contextPath}/login.jsp" class="btn btn-primary" style="padding: 0.9rem 2.25rem; font-size: 1rem;">
                            Get Started →
                        </a>
                        <a href="${pageContext.request.contextPath}/register.jsp" class="btn btn-secondary" style="padding: 0.9rem 2rem; font-size: 1rem;">
                            Create Account
                        </a>
                    </div>

                    <div class="trust-indicators">
                        <div class="trust-item"><span class="trust-check">✓</span> Secure Wallet</div>
                        <div class="trust-item"><span class="trust-check">✓</span> Instant Payments</div>
                        <div class="trust-item"><span class="trust-check">✓</span> Transaction History</div>
                        <div class="trust-item"><span class="trust-check">✓</span> Financial Analytics</div>
                    </div>
                </div>

                <!-- Right Column: Premium Dashboard Preview Card -->
                <div>
                    <div class="hero-mockup-card">
                        <!-- Top Header Pill -->
                        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 1.25rem;">
                            <div style="display: flex; align-items: center; gap: 0.6rem;">
                                <div style="width: 10px; height: 10px; border-radius: 50%; background: #10b981; box-shadow: 0 0 10px #10b981;"></div>
                                <span style="font-size: 0.8rem; font-weight: 600; color: var(--text-muted); text-transform: uppercase; letter-spacing: 0.05em;">Live PayFlow Wallet</span>
                            </div>
                            <span class="trend-badge up">↑ 18% Growth</span>
                        </div>

                        <!-- Live Balance Display -->
                        <div style="margin-bottom: 1.5rem;">
                            <span style="font-size: 0.85rem; color: var(--text-muted);">Available Digital Balance</span>
                            <div style="font-size: 2.75rem; font-weight: 800; color: #ffffff; letter-spacing: -0.03em; margin-top: 0.2rem;">₹12,450.00</div>
                        </div>

                        <!-- Mini Spending Chart Visual -->
                        <div style="background: rgba(15, 23, 42, 0.6); padding: 1rem; border-radius: var(--radius-sm); border: 1px solid var(--border-glass); margin-bottom: 1.25rem;">
                            <div style="display: flex; justify-content: space-between; font-size: 0.75rem; color: var(--text-muted); margin-bottom: 0.6rem;">
                                <span>Monthly Spending Trend</span>
                                <strong style="color: var(--accent);">₹5,800.00</strong>
                            </div>
                            <div style="display: flex; align-items: flex-end; gap: 0.5rem; height: 50px;">
                                <div style="flex:1; background: var(--primary); height: 45%; border-radius: 4px;"></div>
                                <div style="flex:1; background: var(--primary); height: 65%; border-radius: 4px;"></div>
                                <div style="flex:1; background: var(--primary); height: 50%; border-radius: 4px;"></div>
                                <div style="flex:1; background: var(--primary); height: 80%; border-radius: 4px;"></div>
                                <div style="flex:1; background: var(--accent); height: 95%; border-radius: 4px; box-shadow: 0 0 10px rgba(16,185,129,0.4);"></div>
                            </div>
                        </div>

                        <!-- Quick Action Badges -->
                        <div style="display: flex; gap: 0.5rem; margin-bottom: 1.25rem;">
                            <div style="flex: 1; padding: 0.5rem; background: rgba(16, 185, 129, 0.15); border: 1px solid rgba(16, 185, 129, 0.3); border-radius: 8px; text-align: center; font-size: 0.75rem; color: #6ee7b7; font-weight: 600;">➕ Add Money</div>
                            <div style="flex: 1; padding: 0.5rem; background: rgba(99, 102, 241, 0.15); border: 1px solid rgba(99, 102, 241, 0.3); border-radius: 8px; text-align: center; font-size: 0.75rem; color: #a5b4fc; font-weight: 600;">💸 Transfer</div>
                            <div style="flex: 1; padding: 0.5rem; background: rgba(239, 68, 68, 0.15); border: 1px solid rgba(239, 68, 68, 0.3); border-radius: 8px; text-align: center; font-size: 0.75rem; color: #fca5a5; font-weight: 600;">🏦 Withdraw</div>
                        </div>

                        <!-- Recent Item Snippet -->
                        <div style="display: flex; align-items: center; justify-content: space-between; padding: 0.75rem 1rem; background: rgba(15, 23, 42, 0.5); border-radius: var(--radius-sm); border: 1px solid var(--border-glass);">
                            <div style="display: flex; align-items: center; gap: 0.75rem;">
                                <span style="width: 32px; height: 32px; border-radius: 50%; background: rgba(16, 185, 129, 0.15); display: flex; align-items: center; justify-content: center; font-size: 0.85rem;">📥</span>
                                <div>
                                    <div style="font-size: 0.85rem; font-weight: 600; color: white;">Salary Direct Deposit</div>
                                    <div style="font-size: 0.725rem; color: var(--text-dim);">Ref ID: #TXN-9402</div>
                                </div>
                            </div>
                            <span style="font-size: 0.9rem; font-weight: 700; color: #10b981;">+₹4,250.00</span>
                        </div>

                    </div>
                </div>

            </div>
        </section>
    </div>

    <!-- Statistics Section -->
    <section class="stats-section-wrap">
        <div class="stats-grid-4">
            <div>
                <div class="stat-num">2.5M+</div>
                <div class="stat-desc">Transactions Processed</div>
            </div>
            <div>
                <div class="stat-num">99.99%</div>
                <div class="stat-desc">Transfer Success Rate</div>
            </div>
            <div>
                <div class="stat-num">256-bit</div>
                <div class="stat-desc">Bank-Grade Encryption</div>
            </div>
            <div>
                <div class="stat-num">24/7</div>
                <div class="stat-desc">System Availability</div>
            </div>
        </div>
    </section>

    <!-- Features Section -->
    <section id="features" class="landing-section">
        <div class="section-header">
            <h2>Built for Enterprise-Grade Financial Operations</h2>
            <p>Comprehensive digital wallet infrastructure designed with atomic transaction safety, real-time analytics, and bulletproof security.</p>
        </div>

        <div class="features-grid">
            <div class="feature-card">
                <div class="feature-icon icon-add">💳</div>
                <h3 style="margin-bottom: 0.75rem; font-size: 1.25rem;">Digital Wallet</h3>
                <p style="font-size: 0.925rem; color: var(--text-muted);">
                    Manage digital funds in real time with instant deposits, withdrawals, and accurate balance tracking backed by atomic connection pools.
                </p>
            </div>

            <div class="feature-card">
                <div class="feature-icon icon-transfer">💸</div>
                <h3 style="margin-bottom: 0.75rem; font-size: 1.25rem;">Instant Transfers</h3>
                <p style="font-size: 0.925rem; color: var(--text-muted);">
                    Send peer-to-peer payments instantly without intermediaries or extra fees. Every transfer is executed inside a single JDBC transaction.
                </p>
            </div>

            <div class="feature-card">
                <div class="feature-icon icon-add" style="background: rgba(56, 189, 248, 0.15); color: #38bdf8; border-color: rgba(56, 189, 248, 0.3);">📈</div>
                <h3 style="margin-bottom: 0.75rem; font-size: 1.25rem;">Financial Analytics</h3>
                <p style="font-size: 0.925rem; color: var(--text-muted);">
                    Gain deep insight into your spending patterns with interactive monthly expense charts, income tracking, and financial trend breakdowns.
                </p>
            </div>

            <div class="feature-card">
                <div class="feature-icon icon-withdraw">🛡️</div>
                <h3 style="margin-bottom: 0.75rem; font-size: 1.25rem;">Enterprise Security</h3>
                <p style="font-size: 0.925rem; color: var(--text-muted);">
                    Protected by salted password hashing, Servlet session filters, strict PreparedStatements, and automated fraud monitoring.
                </p>
            </div>
        </div>
    </section>

    <!-- How It Works Timeline Section -->
    <section id="how-it-works" class="landing-section" style="background: rgba(15, 23, 42, 0.3); border-top: 1px solid var(--border-glass); border-bottom: 1px solid var(--border-glass);">
        <div class="section-header">
            <h2>How PayFlow Works</h2>
            <p>Start sending payments and managing your wallet in four simple steps.</p>
        </div>

        <div class="timeline-grid">
            <div class="timeline-card">
                <div class="step-num">01</div>
                <h3 style="margin-bottom: 0.5rem;">Register Account</h3>
                <p style="font-size: 0.9rem; color: var(--text-muted);">
                    Create your verified PayFlow customer account in under 60 seconds with simple onboarding.
                </p>
            </div>

            <div class="timeline-card">
                <div class="step-num">02</div>
                <h3 style="margin-bottom: 0.5rem;">Add Money</h3>
                <p style="font-size: 0.9rem; color: var(--text-muted);">
                    Deposit funds securely into your digital wallet from your linked external bank account.
                </p>
            </div>

            <div class="timeline-card">
                <div class="step-num">03</div>
                <h3 style="margin-bottom: 0.5rem;">Transfer Funds</h3>
                <p style="font-size: 0.9rem; color: var(--text-muted);">
                    Send peer-to-peer payments instantly to any registered user email with zero latency.
                </p>
            </div>

            <div class="timeline-card">
                <div class="step-num">04</div>
                <h3 style="margin-bottom: 0.5rem;">Track Transactions</h3>
                <p style="font-size: 0.9rem; color: var(--text-muted);">
                    Monitor your full financial history, download digital receipts, and view visual analytics reports.
                </p>
            </div>
        </div>
    </section>

    <!-- Security Section -->
    <section id="security" class="landing-section">
        <div class="section-header">
            <h2>Multi-Layered Security Architecture</h2>
            <p>Built from the ground up to protect your financial data and prevent unauthorized transactions.</p>
        </div>

        <div class="security-grid">
            <div class="glass-card">
                <div style="font-size: 1.75rem; margin-bottom: 0.75rem;">🔒</div>
                <h4 style="font-size: 1.1rem; margin-bottom: 0.5rem;">Encrypted Passwords</h4>
                <p style="font-size: 0.875rem; color: var(--text-muted);">
                    Passwords are cryptographically hashed using PBKDF2 algorithms with random salts before database persistence.
                </p>
            </div>

            <div class="glass-card">
                <div style="font-size: 1.75rem; margin-bottom: 0.75rem;">🛡️</div>
                <h4 style="font-size: 1.1rem; margin-bottom: 0.5rem;">Secure Sessions</h4>
                <p style="font-size: 0.875rem; color: var(--text-muted);">
                    Protected HTTP session filters prevent unauthorized access to customer wallet endpoints and admin consoles.
                </p>
            </div>

            <div class="glass-card">
                <div style="font-size: 1.75rem; margin-bottom: 0.75rem;">⚡</div>
                <h4 style="font-size: 1.1rem; margin-bottom: 0.5rem;">Prepared Statements</h4>
                <p style="font-size: 0.875rem; color: var(--text-muted);">
                    100% parameterization across all SQL queries guarantees complete protection against SQL injection attacks.
                </p>
            </div>

            <div class="glass-card">
                <div style="font-size: 1.75rem; margin-bottom: 0.75rem;">🔑</div>
                <h4 style="font-size: 1.1rem; margin-bottom: 0.5rem;">Enterprise Authentication</h4>
                <p style="font-size: 0.875rem; color: var(--text-muted);">
                    Strict role-based access control segregates customer portals from administrative auditing tools.
                </p>
            </div>

            <div class="glass-card">
                <div style="font-size: 1.75rem; margin-bottom: 0.75rem;">💳</div>
                <h4 style="font-size: 1.1rem; margin-bottom: 0.5rem;">Safe Transactions</h4>
                <p style="font-size: 0.875rem; color: var(--text-muted);">
                    Atomic database operations ensure zero partial transfers or financial balance desynchronization.
                </p>
            </div>
        </div>
    </section>

    <!-- Footer -->
    <footer class="public-footer-wrap">
        <div class="footer-grid">
            <div class="footer-col">
                <div class="sidebar-logo-icon" style="width: 36px; height: 36px; margin-bottom: 1rem;">
                    <svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
                        <path d="M12 2v20M17 5H9.5a3.5 3.5 0 0 0 0 7h5a3.5 3.5 0 0 1 0 7H6"></path>
                    </svg>
                </div>
                <span class="sidebar-brand" style="font-size: 1.4rem; display: block; margin-bottom: 0.75rem;">PayFlow</span>
                <p style="font-size: 0.875rem; color: var(--text-muted); max-width: 280px;">
                    Enterprise Digital Banking & Payment Architecture built for reliability, security, and high performance.
                </p>
            </div>

            <div class="footer-col">
                <h4>Company</h4>
                <ul>
                    <li><a href="#hero">About PayFlow</a></li>
                    <li><a href="${pageContext.request.contextPath}/login.jsp">Customer Portal</a></li>
                    <li><a href="${pageContext.request.contextPath}/register.jsp">Create Account</a></li>
                </ul>
            </div>

            <div class="footer-col">
                <h4>Features</h4>
                <ul>
                    <li><a href="#features">Digital Wallet</a></li>
                    <li><a href="#features">P2P Transfers</a></li>
                    <li><a href="#features">Financial Analytics</a></li>
                </ul>
            </div>

            <div class="footer-col">
                <h4>Security</h4>
                <ul>
                    <li><a href="#security">Encryption</a></li>
                    <li><a href="#security">Session Protection</a></li>
                    <li><a href="#security">Prepared Statements</a></li>
                </ul>
            </div>

            <div class="footer-col">
                <h4>Support</h4>
                <ul>
                    <li><a href="${pageContext.request.contextPath}/login.jsp">Help Center</a></li>
                    <li><a href="#security">API Safety</a></li>
                    <li><a href="#hero">System Status</a></li>
                </ul>
            </div>
        </div>

        <div class="footer-bottom">
            <div>&copy; 2026 PayFlow Financial Inc. All rights reserved.</div>
            <div style="display: flex; gap: 1.5rem;">
                <a href="#security" style="color: var(--text-dim); text-decoration: none;">Privacy Policy</a>
                <a href="#security" style="color: var(--text-dim); text-decoration: none;">Terms of Service</a>
                <a href="#security" style="color: var(--text-dim); text-decoration: none;">Security Compliance</a>
            </div>
        </div>
    </footer>

    <script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>
