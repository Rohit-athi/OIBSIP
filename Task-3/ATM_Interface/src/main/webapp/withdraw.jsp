<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.atm.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("index.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>ATM System - Withdraw</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="atm-container">
        <div class="atm-header">
            <h1>🏦 ATM System</h1>
            <p>Withdraw Money</p>
        </div>
        <div class="atm-screen">
            <h2>Withdraw Money</h2>
            
            <% if (request.getAttribute("error") != null) { %>
                <div class="alert alert-error">
                    <%= request.getAttribute("error") %>
                </div>
            <% } %>
            
            <% if (request.getAttribute("success") != null) { %>
                <div class="alert alert-success">
                    <%= request.getAttribute("success") %>
                </div>
            <% } %>
            
            <div class="balance-display">
                <h2>Available Balance</h2>
                <div class="amount">₹<%= String.format("%.2f", user.getAccount().getBalance()) %></div>
            </div>
            
            <form action="withdraw" method="post">
                <div class="form-group">
                    <label>Enter Amount</label>
                    <input type="number" name="amount" placeholder="Enter amount" min="100" step="100" required>
                </div>
                <button type="submit" class="btn btn-primary">Withdraw</button>
                <a href="dashboard" class="btn btn-secondary" style="display: block; text-align: center; text-decoration: none; margin-top: 10px;">Cancel</a>
            </form>
        </div>
    </div>
</body>
</html>