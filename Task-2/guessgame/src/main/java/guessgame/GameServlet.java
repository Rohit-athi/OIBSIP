package guessgame;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.Random;

@WebServlet("/GameServlet")
public class GameServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        
        String action = request.getParameter("action");
        
        if ("newGame".equals(action)) {
            startNewGame(session);
        } else if ("reset".equals(action)) {
            resetAllGames(session);
        }
        
        request.getRequestDispatcher("game.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        
        // Initialize game if not exists
        if (session.getAttribute("targetNumber") == null) {
            startNewGame(session);
        }
        
        int targetNumber = (int) session.getAttribute("targetNumber");
        int attemptsLeft = (int) session.getAttribute("attemptsLeft");
        int currentRound = (int) session.getAttribute("currentRound");
        int totalScore = (int) session.getAttribute("totalScore");
        
        try {
            int userGuess = Integer.parseInt(request.getParameter("guess"));
            String message = "";
            String messageType = "";
            
            if (userGuess < 1 || userGuess > 100) {
                message = "Please enter a number between 1 and 100!";
                messageType = "warning";
            } else {
                attemptsLeft--;
                session.setAttribute("attemptsLeft", attemptsLeft);
                
                if (userGuess == targetNumber) {
                    // Calculate score based on attempts used
                    int attemptsUsed = 10 - attemptsLeft;
                    int roundScore = Math.max(100 - (attemptsUsed * 10), 10);
                    totalScore += roundScore;
                    session.setAttribute("totalScore", totalScore);
                    
                    message = "🎉 Congratulations! You guessed it right! Number was " + targetNumber + 
                              ". You earned " + roundScore + " points!";
                    messageType = "success";
                    session.setAttribute("gameWon", true);
                } else if (attemptsLeft <= 0) {
                    message = "😢 Game Over! You've run out of attempts. The number was " + targetNumber + ".";
                    messageType = "danger";
                    session.setAttribute("gameLost", true);
                } else {
                    if (userGuess < targetNumber) {
                        message = "📈 Too low! Try a higher number. Attempts left: " + attemptsLeft;
                    } else {
                        message = "📉 Too high! Try a lower number. Attempts left: " + attemptsLeft;
                    }
                    messageType = "info";
                }
            }
            
            session.setAttribute("message", message);
            session.setAttribute("messageType", messageType);
            
        } catch (NumberFormatException e) {
            session.setAttribute("message", "Please enter a valid number!");
            session.setAttribute("messageType", "warning");
        }
        
        request.getRequestDispatcher("game.jsp").forward(request, response);
    }
    
    private void startNewGame(HttpSession session) {
        Random random = new Random();
        int targetNumber = random.nextInt(100) + 1;
        
        Integer currentRound = (Integer) session.getAttribute("currentRound");
        if (currentRound == null) {
            currentRound = 0;
        }
        currentRound++;
        
        Integer totalScore = (Integer) session.getAttribute("totalScore");
        if (totalScore == null) {
            totalScore = 0;
        }
        
        session.setAttribute("targetNumber", targetNumber);
        session.setAttribute("attemptsLeft", 10);
        session.setAttribute("currentRound", currentRound);
        session.setAttribute("totalScore", totalScore);
        session.setAttribute("message", "Round " + currentRound + " started! Guess a number between 1 and 100. You have 10 attempts.");
        session.setAttribute("messageType", "primary");
        session.setAttribute("gameWon", false);
        session.setAttribute("gameLost", false);
    }
    
    private void resetAllGames(HttpSession session) {
        session.invalidate();
    }
}