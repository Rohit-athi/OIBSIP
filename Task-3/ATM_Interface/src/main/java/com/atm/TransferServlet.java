package com.atm;

import com.atm.Transaction;
import com.atm.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/transfer")
public class TransferServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        request.getRequestDispatcher("transfer.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        String recipient = request.getParameter("recipient");
        double amount = Double.parseDouble(request.getParameter("amount"));

        if (amount < 100) {
            request.setAttribute("error", "Minimum transfer amount is ₹100");
            request.getRequestDispatcher("transfer.jsp").forward(request, response);
            return;
        }

        if (recipient.equals(user.getAccount().getAccountNumber())) {
            request.setAttribute("error", "Cannot transfer to same account");
            request.getRequestDispatcher("transfer.jsp").forward(request, response);
            return;
        }

        if (user.getAccount().withdraw(amount)) {
            user.getAccount().addTransaction(new Transaction("Transfer", amount, false, recipient));
            request.setAttribute("success", "Successfully transferred ₹" + amount);
            request.getRequestDispatcher("transfer.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Insufficient balance");
            request.getRequestDispatcher("transfer.jsp").forward(request, response);
        }
    }
}