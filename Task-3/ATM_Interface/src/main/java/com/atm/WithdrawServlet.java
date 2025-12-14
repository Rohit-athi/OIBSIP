package com.atm;

import com.atm.Transaction;
import com.atm.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/withdraw")
public class WithdrawServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        request.getRequestDispatcher("withdraw.jsp").forward(request, response);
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
            request.setAttribute("error", "Minimum withdrawal amount is ₹100");
            request.getRequestDispatcher("withdraw.jsp").forward(request, response);
            return;
        }

        if (user.getAccount().withdraw(amount)) {
            user.getAccount().addTransaction(new Transaction("Withdraw", amount, false));
            request.setAttribute("success", "Successfully withdrawn ₹" + amount);
            request.getRequestDispatcher("withdraw.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Insufficient balance");
            request.getRequestDispatcher("withdraw.jsp").forward(request, response);
        }
    }
}