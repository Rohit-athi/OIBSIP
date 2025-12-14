package com.atm;

import com.atm.User;
import com.atm.UserDatabase;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String userId = request.getParameter("userId");
        String pin = request.getParameter("pin");

        User user = UserDatabase.authenticate(userId, pin);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setMaxInactiveInterval(1800); // 30 minutes
            response.sendRedirect("dashboard");
        } else {
            request.setAttribute("error", "Invalid User ID or PIN");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
}