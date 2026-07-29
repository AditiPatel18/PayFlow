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

/**
 * Controller displaying P2P Money Transfer page with current wallet balance.
 */
@WebServlet("/customer/transfer")
public class TransferServlet extends HttpServlet {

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

        try {
            Wallet wallet = walletService.getWallet(userId);
            request.setAttribute("wallet", wallet);
            request.getRequestDispatcher("/customer/transfer.jsp").forward(request, response);
        } catch (WalletException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/customer/transfer.jsp").forward(request, response);
        }
    }
}
