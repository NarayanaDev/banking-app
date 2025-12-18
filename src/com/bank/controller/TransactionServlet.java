package com.bank.controller;

import com.bank.dao.AccountDAO;
import com.bank.model.Account;
import com.bank.model.User;
import com.bank.service.TransactionService;
import com.bank.model.Transaction;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/transactions")
public class TransactionServlet extends HttpServlet {

    private TransactionService txService = new TransactionService();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        Account account = AccountDAO.getAccountByUserId(user.getUserId());

        String type = req.getParameter("type");
        String amountStr = req.getParameter("amount");
        String desc = req.getParameter("description");

        try {
            BigDecimal amount = new BigDecimal(amountStr);
            boolean success = false;

            if ("DEPOSIT".equalsIgnoreCase(type)) {
                success = txService.deposit(account, amount, desc);

            } else if ("WITHDRAW".equalsIgnoreCase(type)) {
                success = txService.withdraw(account, amount, desc);

            } else if ("TRANSFER".equalsIgnoreCase(type)) {
                String targetAcc = req.getParameter("targetAccountNumber");
                success = txService.transfer(account, targetAcc, amount);
            }

            if (!success) {
                session.setAttribute("txError", "Transaction failed");
            }

        } catch (Exception e) {
            session.setAttribute("txError", "Invalid amount");
        }

        resp.sendRedirect("transactions");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        Account account = AccountDAO.getAccountByUserId(user.getUserId());

        List<Transaction> txns = txService.getTransactions(account.getAccountId());

        req.setAttribute("transactions", txns);
        req.setAttribute("account", account);
        req.getRequestDispatcher("transactions.jsp").forward(req, resp);
    }
}
