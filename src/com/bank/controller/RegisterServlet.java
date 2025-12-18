package com.bank.controller;

import com.bank.dao.UserDAO;
import com.bank.dao.AccountDAO;
import com.bank.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String fullName = req.getParameter("fullName");
        String email = req.getParameter("email");

        // Basic validation
        if (username == null || password == null ||
            username.isBlank() || password.isBlank()) {

            req.setAttribute("error", "Username and password are required");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);   
        user.setFullName(fullName);
        user.setEmail(email);

        if (UserDAO.register(user)) {
            User created = UserDAO.findByUsername(username);
            if (created != null) {
                boolean accCreated;
                String accountNumber;
                do {
                    accountNumber = String.valueOf(
                    ThreadLocalRandom.current().nextLong(1_000_000_000_000L, 9_999_999_999_999L));

                    accCreated = AccountDAO.createAccount(
                            created.getUserId(),
                            accountNumber,
                            new BigDecimal("0.00"),
                            "SAVINGS"
                    );
                } while (!accCreated);

                resp.sendRedirect("login.jsp");
                return;
            }
        }

        req.setAttribute("error", "Registration failed. Try a different username.");
        req.getRequestDispatcher("register.jsp").forward(req, resp);
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect("register.jsp");
    }
}
