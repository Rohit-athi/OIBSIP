# 🎮 Guess the Number Game

A fun and interactive web-based number guessing game built with Java Servlets, JSP, HTML, and CSS.

## 📝 Description

This is a classic "Guess the Number" game where the computer generates a random number between 1 and 100, and the player tries to guess it. The game provides hints (higher/lower) after each guess and includes a scoring system based on the number of attempts used.

## ✨ Features

- **Random Number Generation**: Computer generates a random number between 1-100
- **Limited Attempts**: Players have 10 attempts per round
- **Smart Hints**: Receive "too high" or "too low" feedback after each guess
- **Scoring System**: Earn points based on how quickly you guess (fewer attempts = higher score)
- **Multiple Rounds**: Play unlimited rounds and accumulate your total score
- **Session Management**: Game state is maintained across requests
- **Responsive Design**: Beautiful gradient UI that works on all devices
- **Real-time Feedback**: Visual alerts for different game states

## 🎯 Scoring System

- Base score: 100 points per round
- Deduction: 10 points per attempt used
- Minimum score: 10 points per round
- **Example**: Guess correctly in 3 attempts = 70 points (100 - 30)

## 📁 Project Structure

```
GuessTheNumberGame/
│
├── src/
│   └── com/
│       └── guessgame/
│          └── GameServlet.java
│
└──  WebContent/
    ├── WEB-INF/
    │   └── web.xml
    ├── game.jsp
    └── style.css
 
 ```

## 🛠️ Technologies Used

- **Backend**: Java Servlets (Java EE)
- **Frontend**: JSP (JavaServer Pages)
- **Styling**: CSS3 with gradients and animations
- **Server**: Apache Tomcat (or any Java EE compatible server)

## 📋 Prerequisites

- Java JDK 8 or higher
- Apache Tomcat 8.5 or higher (or any Java EE compatible server)
- IDE (Eclipse, IntelliJ IDEA, or NetBeans) with Java EE support

## 🚀 Installation & Setup

### Method 1: Using Eclipse IDE

1. **Clone or download the project files**

2. **Create a Dynamic Web Project in Eclipse**
   - File → New → Dynamic Web Project
   - Project name: `GuessTheNumberGame`
   - Target runtime: Apache Tomcat
   - Click Finish

3. **Add the source files**
   - Create package: `com.guessgame.servlet` in `src` folder
   - Copy `GameServlet.java` to this package

4. **Add web content files**
   - Copy `game.jsp` to `WebContent` folder
   - Copy `style.css` to `WebContent` folder
   - Copy `web.xml` to `WebContent/WEB-INF` folder

5. **Configure the server**
   - Right-click on project → Properties
   - Select "Targeted Runtimes"
   - Check Apache Tomcat
   - Apply and Close

6. **Run the project**
   - Right-click on project → Run As → Run on Server
   - Select Apache Tomcat server
   - Click Finish

### Method 2: Command Line Deployment

1. **Compile the Java servlet**
   ```bash
   javac -cp /path/to/servlet-api.jar -d WEB-INF/classes src/com/guessgame/servlet/GameServlet.java
   ```

2. **Create WAR file**
   ```bash
   jar -cvf GuessTheNumberGame.war *
   ```

3. **Deploy to Tomcat**
   - Copy the WAR file to Tomcat's `webapps` directory
   - Start Tomcat server
   - Access: `http://localhost:8080/GuessTheNumberGame/`

## 🎮 How to Play

1. **Start the Game**
   - Open the application in your web browser
   - A random number between 1-100 is generated automatically

2. **Make Your Guess**
   - Enter a number between 1 and 100 in the input field
   - Click "Submit Guess"

3. **Receive Feedback**
   - "Too low!" - Try a higher number
   - "Too high!" - Try a lower number
   - Congratulations! - You guessed correctly!

4. **Score Points**
   - Guess quickly to earn more points
   - Your total score accumulates across rounds

5. **Play Multiple Rounds**
   - Click "Next Round" after winning or losing
   - Try to beat your previous scores!

6. **Reset Anytime**
   - Click "Reset Game" to start fresh with score at 0

## 🎨 Game Features Breakdown

### Attempt Limiting
- Each round gives you 10 attempts
- Attempts remaining is displayed in real-time
- Game ends if you run out of attempts

### Multiple Rounds
- Play unlimited consecutive rounds
- Round counter tracks your progress
- Each round generates a new random number

### Score Display
- Real-time score updates
- Total score accumulates across all rounds
- Score highlighted prominently on the dashboard

### Points System
- Points awarded based on efficiency
- Fewer attempts = Higher score
- Bonus points for quick guesses

## 🔧 Configuration

### Session Timeout
Default session timeout is 30 minutes. To change it, edit `web.xml`:

```xml
<session-config>
    <session-timeout>45</session-timeout> <!-- in minutes -->
</session-config>
```

### Difficulty Settings
To modify game difficulty, edit `GameServlet.java`:

```java
// Change number range
int targetNumber = random.nextInt(200) + 1; // 1-200 instead of 1-100

// Change attempts
session.setAttribute("attemptsLeft", 15); // 15 attempts instead of 10

// Modify scoring
int roundScore = Math.max(150 - (attemptsUsed * 15), 20); // Adjust multiplier
```

## 📱 Responsive Design

The game is fully responsive and works on:
- Desktop computers
- Tablets
- Mobile phones
- All modern web browsers

## 🐛 Troubleshooting

### Common Issues

**Issue**: 404 Error when accessing the application
- **Solution**: Ensure the server is running and the context path is correct

**Issue**: Servlet not found
- **Solution**: Check that `GameServlet.java` is in the correct package and compiled

**Issue**: JSP not rendering
- **Solution**: Verify `game.jsp` is in the `WebContent` folder

**Issue**: CSS not loading
- **Solution**: Ensure `style.css` is in the same directory as `game.jsp`

**Issue**: Session data lost
- **Solution**: Check that cookies are enabled in your browser

## 🔒 Security Considerations

- Input validation prevents non-numeric entries
- Range checking ensures numbers are between 1-100
- Session management prevents data leakage between users
- No sensitive data stored in sessions

