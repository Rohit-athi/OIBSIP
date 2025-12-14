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
    <title>ATM System - Dashboard</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="atm-container">
        <div class="atm-header">
            <h1>🏦 ATM System</h1>
            <p>Secure Banking Solution</p>
        </div>
        <div class="atm-screen">
            <div class="user-info">
                <p><strong>Welcome,</strong> <%= user.getName() %></p>
                <p><strong>Account:</strong> <%= user.getAccount().getAccountNumber() %></p>
            </div>
            
            <div class="balance-display">
                <h2>Current Balance</h2>
                <div class="amount">₹<%= String.format("%.2f", user.getAccount().getBalance()) %></div>
            </div>
            
            <div class="menu-grid">
                <a href="transactions" class="menu-btn">📊 Transactions</a>
                <a href="withdraw" class="menu-btn">💸 Withdraw</a>
                <a href="deposit" class="menu-btn">💰 Deposit</a>
                <a href="transfer" class="menu-btn">🔄 Transfer</a>
            </div>
            
            <a href="logout" class="btn btn-danger" style="margin-top: 20px; display: block; text-align: center; text-decoration: none;">Quit</a>
        </div>
    </div>
</body>
</html>