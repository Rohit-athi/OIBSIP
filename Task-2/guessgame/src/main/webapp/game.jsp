<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Guess the Number Game</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="container">
        <div class="game-card">
            <h1 class="title">🎮 Guess the Number Game</h1>
            
            <!-- Score Board -->
            <div class="scoreboard">
                <div class="score-item">
                    <span class="label">Round:</span>
                    <span class="value"><%= session.getAttribute("currentRound") != null ? session.getAttribute("currentRound") : 0 %></span>
                </div>
                <div class="score-item">
                    <span class="label">Total Score:</span>
                    <span class="value score-highlight"><%= session.getAttribute("totalScore") != null ? session.getAttribute("totalScore") : 0 %></span>
                </div>
                <div class="score-item">
                    <span class="label">Attempts Left:</span>
                    <span class="value"><%= session.getAttribute("attemptsLeft") != null ? session.getAttribute("attemptsLeft") : 10 %></span>
                </div>
            </div>
            
            <!-- Message Display -->
            <% 
                String message = (String) session.getAttribute("message");
                String messageType = (String) session.getAttribute("messageType");
                if (message != null && !message.isEmpty()) {
            %>
                <div class="alert alert-<%= messageType %>">
                    <%= message %>
                </div>
            <% } %>
            
            <!-- Game Form -->
            <% 
                Boolean gameWon = (Boolean) session.getAttribute("gameWon");
                Boolean gameLost = (Boolean) session.getAttribute("gameLost");
                boolean gameActive = (gameWon == null || !gameWon) && (gameLost == null || !gameLost);
            %>
            
            <% if (gameActive) { %>
                <form action="GameServlet" method="post" class="game-form">
                    <div class="input-group">
                        <input type="number" 
                               name="guess" 
                               class="guess-input" 
                               placeholder="Enter your guess (1-100)" 
                               min="1" 
                               max="100" 
                               required 
                               autofocus>
                        <button type="submit" class="btn btn-primary">Submit Guess</button>
                    </div>
                </form>
            <% } %>
            
            <!-- Action Buttons -->
            <div class="button-group">
                <% if (!gameActive) { %>
                    <a href="GameServlet?action=newGame" class="btn btn-success">Next Round</a>
                <% } %>
                <a href="GameServlet?action=reset" class="btn btn-danger">Reset Game</a>
            </div>
            
            <!-- Game Instructions -->
            <div class="instructions">
                <h3>How to Play:</h3>
                <ul>
                    <li>The computer generates a random number between 1 and 100</li>
                    <li>You have 10 attempts to guess the number</li>
                    <li>After each guess, you'll get hints (higher/lower)</li>
                    <li>Score points based on how quickly you guess (fewer attempts = more points)</li>
                    <li>Play multiple rounds to increase your total score!</li>
                </ul>
            </div>
        </div>
    </div>
</body>
</html>