// Number Guessing Game
// CodSoft Task 1
// File: number_guessing_game.java
// Class: number_guessing_game (must match filename)

import java.util.Scanner;
import java.util.Random;

public class number_guessing_game {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        
        int totalScore = 0;
        int gamesPlayed = 0;
        int gamesWon = 0;
        boolean continuePlaying = true;
        
        System.out.println("==================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("==================================");
        System.out.println();
        
        while (continuePlaying) {
            gamesPlayed++;
            
            int secretNumber = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 10;
            boolean guessedCorrectly = false;
            int roundScore = 0;
            
            System.out.println("Game " + gamesPlayed + ": I'm thinking of a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");
            System.out.println();
            
            while (attempts < maxAttempts && !guessedCorrectly) {
                attempts++;
                System.out.print("Attempt " + attempts + "/" + maxAttempts + " - Enter guess: ");
                
                // Get user input
                int userGuess;
                try {
                    userGuess = input.nextInt();
                } catch (Exception e) {
                    System.out.println("Please enter a valid number!");
                    input.next(); // Clear invalid input
                    attempts--; // Don't count this attempt
                    continue;
                }
                
                // Check if guess is valid
                if (userGuess < 1 || userGuess > 100) {
                    System.out.println("Please enter a number between 1 and 100");
                    attempts--; // Don't count this attempt
                    continue;
                }
                
                // Check the guess
                if (userGuess == secretNumber) {
                    guessedCorrectly = true;
                    gamesWon++;
                    
                    // Calculate score
                    roundScore = (maxAttempts - attempts + 1) * 10;
                    totalScore += roundScore;
                    
                    System.out.println();
                    System.out.println("CORRECT! You guessed it!");
                    System.out.println("Number of attempts: " + attempts);
                    System.out.println("Round score: " + roundScore + " points");
                    
                } else if (userGuess < secretNumber) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }
                
                // Show remaining attempts
                if (!guessedCorrectly && attempts < maxAttempts) {
                    System.out.println("Attempts remaining: " + (maxAttempts - attempts));
                }
                
                System.out.println();
            }
            
            // If player didn't guess correctly
            if (!guessedCorrectly) {
                System.out.println("Game over! You've used all " + maxAttempts + " attempts.");
                System.out.println("The number was: " + secretNumber);
            }
            
            // Display current statistics
            System.out.println();
            System.out.println("=== Current Statistics ===");
            System.out.println("Games played: " + gamesPlayed);
            System.out.println("Games won: " + gamesWon);
            System.out.println("Total score: " + totalScore);
            
            if (gamesPlayed > 0) {
                double winPercentage = (double) gamesWon / gamesPlayed * 100;
                System.out.printf("Win rate: %.1f%%\n", winPercentage);
            }
            
            // Ask to play again
            System.out.println();
            System.out.print("Play another round? (yes/no): ");
            String response = input.next().toLowerCase();
            
            if (response.equals("no") || response.equals("n")) {
                continuePlaying = false;
            } else if (!response.equals("yes") && !response.equals("y")) {
                System.out.println("Assuming 'no'. Ending game.");
                continuePlaying = false;
            }
            
            System.out.println();
            System.out.println("----------------------------------");
            System.out.println();
        }
        
        // Display final results
        System.out.println("==================================");
        System.out.println("         FINAL RESULTS");
        System.out.println("==================================");
        System.out.println();
        
        System.out.println("Total games played: " + gamesPlayed);
        System.out.println("Games won: " + gamesWon);
        
        if (gamesPlayed > 0) {
            System.out.println("Games lost: " + (gamesPlayed - gamesWon));
            double finalWinRate = (double) gamesWon / gamesPlayed * 100;
            System.out.printf("Final win rate: %.1f%%\n", finalWinRate);
            System.out.println("Final score: " + totalScore);
            
            // Performance feedback
            System.out.println();
            System.out.println("Performance Summary:");
            if (gamesWon == gamesPlayed) {
                System.out.println("Perfect! You won every game!");
            } else if (finalWinRate >= 70) {
                System.out.println("Excellent! Great guessing skills!");
            } else if (finalWinRate >= 50) {
                System.out.println("Good job! Well done!");
            } else if (finalWinRate >= 30) {
                System.out.println("Fair attempt. Keep practicing!");
            } else {
                System.out.println("Better luck next time!");
            }
        }
        
        System.out.println();
        System.out.println("Thank you for playing!");
        System.out.println("==================================");
        
        input.close();
    }
}