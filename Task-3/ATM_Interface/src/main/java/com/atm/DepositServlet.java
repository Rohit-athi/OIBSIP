package com.atm;

import com.atm.Transaction;
import com.atm.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/deposit")
public class DepositServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        request.getRequestDispatcher("deposit.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        double amount = Double.parseDouble(request.getParameter("amount"));

        if (amount < 100) {
            request.setAttribute("error", "Minimum deposit amount is ₹100");
            request.getRequestDispatcher("deposit.jsp").forward(request, response);
            return;
        }

        user.getAccount().deposit(amount);
        user.getAccount().addTransaction(new Transaction("Deposit", amount, true));
        request.setAttribute("success", "Successfully deposited ₹" + amount);
        request.getRequestDispatcher("deposit.jsp").forward(request, response);
    }
}
