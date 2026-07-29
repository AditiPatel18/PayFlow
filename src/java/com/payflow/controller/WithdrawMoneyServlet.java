package com.payflow.controller;

import com.payflow.service.WalletService;
import com.payflow.service.WalletService.WalletException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;

/**
 * Controller handling Withdraw Money operations from Customer Wallet.
 */
@WebServlet("/customer/wallet/withdraw")
public class WithdrawMoneyServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private WalletService walletService;

    @Override
    public void init() throws ServletException {
        this.walletService = new WalletService();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user_id") == null) {
            response.sendRedirect(request.getContextPath() + "/login?auth=required");
            return;
        }

        Long userId = (Long) session.getAttribute("user_id");
        String amountStr = request.getParameter("amount");
        String remarks = request.getParameter("remarks");

        try {
            if (amountStr == null || amountStr.trim().isEmpty()) {
                throw new WalletException("Please enter a valid withdrawal amount.");
            }

            BigDecimal amount;
            try {
                amount = new BigDecimal(amountStr.trim());
            } catch (NumberFormatException e) {
                throw new WalletException("Invalid amount format. Please enter a valid number.");
            }

            walletService.withdrawMoney(userId, amount, remarks);

            // Redirect to wallet page with success notification
            response.sendRedirect(request.getContextPath() + "/customer/wallet?success=withdraw");

        } catch (WalletException e) {
            request.setAttribute("error", e.getMessage());
            // Re-load wallet details and forward back to wallet page
            try {
                request.setAttribute("wallet", walletService.getWallet(userId));
                request.setAttribute("transactions", walletService.getRecentTransactions(userId, 5));
            } catch (WalletException ignored) {
            }
            request.getRequestDispatcher("/customer/wallet.jsp").forward(request, response);
        }
    }
}
