package com.payflow.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Logger;

/**
 * Authentication Filter ensuring secure access control across PayFlow endpoints.
 * Protects application resources while exempting public authentication, static assets, and error handlers.
 */
@WebFilter("/*")
public class AuthenticationFilter implements Filter {

    private static final Logger LOGGER = Logger.getLogger(AuthenticationFilter.class.getName());

    // Explicit list of URIs exempt from authentication checks
    private static final Set<String> ALLOWED_EXACT_PATHS = new HashSet<>(Arrays.asList(
            "",
            "/",
            "/index.jsp",
            "/login",
            "/login.jsp",
            "/register",
            "/register.jsp",
            "/404.jsp",
            "/500.jsp",
            "/error.jsp",
            "/favicon.ico"
    ));

    // Prefix patterns exempt from authentication checks
    private static final String[] ALLOWED_PREFIXES = {
            "/css/",
            "/js/",
            "/images/",
            "/assets/"
    };

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        LOGGER.info("AuthenticationFilter initialized successfully.");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String requestURI = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();
        String path = requestURI.substring(contextPath.length());

        // Check if path is exempt from authentication
        if (isPublicPath(path)) {
            chain.doFilter(request, response);
            return;
        }

        // Check session authentication status
        HttpSession session = httpRequest.getSession(false);
        boolean loggedIn = (session != null && session.getAttribute("user") != null);

        if (loggedIn) {
            String role = (String) session.getAttribute("role");

            // Role-based URL protection
            if (path.startsWith("/admin") && !"ADMIN".equals(role)) {
                LOGGER.warning("Non-admin user attempted to access admin resource: " + path);
                httpResponse.sendRedirect(contextPath + "/customer/dashboard");
                return;
            }

            if (path.startsWith("/customer") && !"CUSTOMER".equals(role)) {
                LOGGER.warning("Non-customer user attempted to access customer resource: " + path);
                httpResponse.sendRedirect(contextPath + "/admin/dashboard");
                return;
            }

            // Authorized, proceed
            chain.doFilter(request, response);
        } else {
            // User is unauthenticated, prevent caching and redirect to login page
            httpResponse.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
            httpResponse.setHeader("Pragma", "no-cache");
            httpResponse.setDateHeader("Expires", 0);
            
            LOGGER.info("Unauthorized access attempt to " + path + ". Redirecting to login.");
            httpResponse.sendRedirect(contextPath + "/login?auth=required");
        }
    }

    /**
     * Determines whether target URL path is publicly accessible without authentication.
     */
    private boolean isPublicPath(String path) {
        if (ALLOWED_EXACT_PATHS.contains(path)) {
            return true;
        }
        for (String prefix : ALLOWED_PREFIXES) {
            if (path.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void destroy() {
        LOGGER.info("AuthenticationFilter destroyed.");
    }
}
