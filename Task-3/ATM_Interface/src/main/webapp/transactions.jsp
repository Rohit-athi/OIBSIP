<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.atm.User, com.atm.Transaction, java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("index.jsp");
        return;
    }
    List<Transaction> transactions = user.getAccount().getTransactions();
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>ATM System - Transactions</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="atm-container">
        <div class="atm-header">
            <h1>🏦 ATM System</h1>
            <p>Transaction History</p>
        </div>
        <div class="atm-screen">
            <h2>Transaction History</h2>
            
            <div class="transaction-list">
                <% if (transactions.isEmpty()) { %>
                    <p style="text-align: center; color: #666;">No transactions found</p>
                <% } else { %>
                    <% for (Transaction t : transactions) { %>
                        <div class="transaction-item">
                            <div>
                                <div class="transaction-type">
                                    <%= t.getType() %>
                                    <% if (t.getRecipient() != null) { %>
                                        to <%= t.getRecipient() %>
                                    <% } %>
                                </div>
                                <div class="transaction-date"><%= t.getDate() %></div>
                            </div>
                            <div class="transaction-amount <%= t.isCredit() ? "credit" : "debit" %>">
                                <%= t.isCredit() ? "+" : "-" %>₹<%= String.format("%.2f", t.getAmount()) %>
                            </div>
                        </div>
                    <% } %>
                <% } %>
            </div>
            
            <a href="dashboard" class="btn btn-secondary" style="display: block; text-align: center; text-decoration: none; margin-top: 20px;">Back to Menu</a>
        </div>
    </div>
</body>
</html>