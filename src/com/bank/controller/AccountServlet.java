package com.bank.controller;

import com.bank.model.User;
import com.bank.model.Account;
import com.bank.service.AccountService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/account")
public class AccountServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        // SERVICE LAYER — clean approach
        AccountService accountService = new AccountService();
        Account account = accountService.getAccountByUserId(user.getUserId());

        req.setAttribute("account", account);
        req.getRequestDispatcher("account.jsp").forward(req, resp);
    }
}
