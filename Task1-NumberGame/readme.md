# Task 1: Number Guessing Game

## 🎯 Project Description
A console-based number guessing game developed in Java for CodSoft Internship Task 1. The computer generates a random number, and the player has limited attempts to guess it correctly.

## 📋 Features
- ✅ Random number generation between 1-100
- ✅ User input validation
- ✅ Intelligent feedback (too high/too low)
- ✅ Limited attempts (10 per round)
- ✅ Multiple rounds support
- ✅ Score calculation based on attempts
- ✅ Game statistics tracking
- ✅ Error handling for invalid inputs

## 🎮 How to Play
1. The computer selects a random number between 1 and 100
2. You have 10 attempts to guess the number
3. After each guess, you'll receive feedback:
   - "Too high!" if your guess is above the number
   - "Too low!" if your guess is below the number
4. Your score is calculated based on how quickly you guess
5. You can play multiple rounds

## 💻 Installation & Usage

### Prerequisites
- Java Development Kit (JDK) 8 or above
- Command line terminal

### Steps to Run
```bash
# Navigate to project folder
cd Task1-NumberGame

# Compile the Java program
javac number_guessing_game.java

# Run the game
java number_guessing_game
