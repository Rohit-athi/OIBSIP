<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>ATM System - Login</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="atm-container">
        <div class="atm-header">
            <h1>🏦 ATM System</h1>
            <p>Secure Banking Solution</p>
        </div>
        <div class="atm-screen">
            <h2>Welcome</h2>
            
            <% if (request.getAttribute("error") != null) { %>
                <div class="alert alert-error">
                    <%= request.getAttribute("error") %>
                </div>
            <% } %>
            
            <form action="login" method="post">
                <div class="form-group">
                    <label>User ID</label>
                    <input type="text" name="userId" placeholder="Enter User ID" required>
                </div>
                <div class="form-group">
                    <label>PIN</label>
                    <input type="password" name="pin" placeholder="Enter 4-digit PIN" maxlength="4" required>
                </div>
                <button type="submit" class="btn btn-primary">Login</button>
            </form>
            
          <!---  <div class="demo-credentials">
                <h3>Demo Credentials:</h3>
                <p><strong>User ID:</strong> 1001 | <strong>PIN:</strong> 1234</p>
                <p><strong>User ID:</strong> 1002 | <strong>PIN:</strong> 5678</p>
                <p><strong>User ID:</strong> 1003 | <strong>PIN:</strong> 9012</p>
            </div>--->
        </div>
    </div>
</body>
</html>