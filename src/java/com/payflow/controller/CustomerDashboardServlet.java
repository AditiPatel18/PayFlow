package com.payflow.controller;

import com.payflow.model.Wallet;
import com.payflow.service.WalletService;
import com.payflow.service.WalletService.WalletException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;
import com.payflow.model.Transaction;

/**
 * Controller serving Customer Dashboard view with live wallet balance summary.
 */
@WebServlet("/customer/dashboard")
public class CustomerDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private WalletService walletService;

    @Override
    public void init() throws ServletException {
        this.walletService = new WalletService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login?auth=required");
            return;
        }

        String role = (String) session.getAttribute("role");
        if (!"CUSTOMER".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            return;
        }

        Long userId = (Long) session.getAttribute("user_id");
        try {
            Wallet wallet = walletService.getWallet(userId);
            request.setAttribute("wallet", wallet);

            List<Transaction> transactions = walletService.getRecentTransactions(userId, 10);
            request.setAttribute("transactions", transactions);

            java.math.BigDecimal totalIncome = walletService.getTotalIncome(userId);
            java.math.BigDecimal totalExpenses = walletService.getTotalExpenses(userId);
            List<com.payflow.dao.TransactionDAO.MonthlySpending> monthlySpending = walletService.getMonthlySpending(userId);
            String topCategory = walletService.getTopCategory(userId);
            java.math.BigDecimal savingsRate = walletService.getSavingsRate(userId);

            request.setAttribute("totalIncome", totalIncome);
            request.setAttribute("totalExpenses", totalExpenses);
            request.setAttribute("monthlySpending", monthlySpending);
            request.setAttribute("topCategory", topCategory);
            request.setAttribute("savingsRate", savingsRate);

        } catch (WalletException e) {
            request.setAttribute("walletError", e.getMessage());
        }

        request.getRequestDispatcher("/customer/dashboard.jsp").forward(request, response);
    }
}
