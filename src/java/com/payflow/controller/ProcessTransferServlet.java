package com.payflow.controller;

import com.payflow.service.TransferService;
import com.payflow.service.TransferService.TransferException;
import com.payflow.service.WalletService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Controller processing Peer-to-Peer Money Transfer form submissions.
 */
@WebServlet("/customer/transfer/process")
public class ProcessTransferServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private TransferService transferService;
    private WalletService walletService;

    @Override
    public void init() throws ServletException {
        this.transferService = new TransferService();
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

        Long senderId = (Long) session.getAttribute("user_id");
        String receiverEmail = request.getParameter("receiverEmail");
        String amountStr = request.getParameter("amount");
        String remarks = request.getParameter("remarks");

        try {
            if (amountStr == null || amountStr.trim().isEmpty()) {
                throw new TransferException("Please enter a valid transfer amount.");
            }

            BigDecimal amount;
            try {
                amount = new BigDecimal(amountStr.trim());
            } catch (NumberFormatException e) {
                throw new TransferException("Invalid amount format. Please enter a valid number.");
            }

            // Execute transfer in service layer
            transferService.transferMoney(senderId, receiverEmail, amount, remarks);

            // Redirect with success query params
            String encodedReceiver = URLEncoder.encode(receiverEmail != null ? receiverEmail.trim() : "", StandardCharsets.UTF_8);
            response.sendRedirect(request.getContextPath() + "/customer/transfer?success=true&amount=" + amount + "&receiver=" + encodedReceiver);

        } catch (TransferException e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("receiverEmail", receiverEmail);
            request.setAttribute("amount", amountStr);
            request.setAttribute("remarks", remarks);

            try {
                request.setAttribute("wallet", walletService.getWallet(senderId));
            } catch (Exception ignored) {
            }

            request.getRequestDispatcher("/customer/transfer.jsp").forward(request, response);
        }
    }
}
