package com.payflow.controller;

import com.payflow.model.Transaction;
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

/**
 * Controller displaying Customer Wallet details and recent transaction history.
 */
@WebServlet("/customer/wallet")
public class WalletServlet extends HttpServlet {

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
        if (session == null || session.getAttribute("user_id") == null) {
            response.sendRedirect(request.getContextPath() + "/login?auth=required");
            return;
        }

        Long userId = (Long) session.getAttribute("user_id");

        String keyword = request.getParameter("keyword");
        String type = request.getParameter("type");
        String status = request.getParameter("status");
        String dateRange = request.getParameter("dateRange");
        String startDate = request.getParameter("startDate");
        String endDate = request.getParameter("endDate");
        String minAmtStr = request.getParameter("minAmount");
        String maxAmtStr = request.getParameter("maxAmount");
        String sort = request.getParameter("sort");
        String pageStr = request.getParameter("page");

        java.math.BigDecimal minAmount = null;
        if (minAmtStr != null && !minAmtStr.trim().isEmpty()) {
            try { minAmount = new java.math.BigDecimal(minAmtStr.trim()); } catch (Exception ignored) {}
        }
        java.math.BigDecimal maxAmount = null;
        if (maxAmtStr != null && !maxAmtStr.trim().isEmpty()) {
            try { maxAmount = new java.math.BigDecimal(maxAmtStr.trim()); } catch (Exception ignored) {}
        }

        int page = 1;
        if (pageStr != null && !pageStr.trim().isEmpty()) {
            try { page = Math.max(1, Integer.parseInt(pageStr.trim())); } catch (Exception ignored) {}
        }
        int pageSize = 10;

        try {
            Wallet wallet = walletService.getWallet(userId);
            WalletService.TransactionSearchResult searchResult = walletService.searchTransactions(
                userId, keyword, type, status, dateRange, startDate, endDate, minAmount, maxAmount, sort, page, pageSize
            );

            request.setAttribute("wallet", wallet);
            request.setAttribute("searchResult", searchResult);
            request.setAttribute("transactions", searchResult.getTransactions());

            request.setAttribute("keyword", keyword);
            request.setAttribute("type", type);
            request.setAttribute("status", status);
            request.setAttribute("dateRange", dateRange);
            request.setAttribute("startDate", startDate);
            request.setAttribute("endDate", endDate);
            request.setAttribute("minAmount", minAmtStr);
            request.setAttribute("maxAmount", maxAmtStr);
            request.setAttribute("sort", sort);

            request.getRequestDispatcher("/customer/wallet.jsp").forward(request, response);

        } catch (WalletException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/customer/wallet.jsp").forward(request, response);
        }
    }
}
