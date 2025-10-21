import java.util.Random;
import java.util.Scanner;
public class main
{
    public static void main(String[] args) {
        // 1. Setup Random and Scanner objects
        Random rnd = new Random(); // [cite: 15]
        Scanner scanner = new Scanner(System.in);
        String playAgain;

        // Outer do-while loop to control multiple games (Play Again feature)
        do {
            // Variables for the game
            int die1, die2, crapsRoll;
            int thePoint = 0;
            boolean gameWon = false;
            boolean gameOver = false;


            die1 = rnd.nextInt(6) + 1;
            die2 = rnd.nextInt(6) + 1;
            crapsRoll = die1 + die2;

            System.out.println("Initial Roll: Die 1 = " + die1 + ", Die 2 = " + die2 + ", Sum = " + crapsRoll); //


            if (crapsRoll == 7 || crapsRoll == 11) {

                System.out.println("You won with a natural! 🎉"); //
                gameOver = true;
            } else if (crapsRoll == 2 || crapsRoll == 3 || crapsRoll == 12) {
                // Craps Loss
                System.out.println("Crapped out and lost. 😔"); //
                gameOver = true;
            } else {
                // Set the Point
                thePoint = crapsRoll;
                System.out.println("Point is set to: " + thePoint); // [cite: 36]

                // 3. Subsequent Rolls Logic (while loop)
                // This loop runs until the point is made or a 7 is rolled
                while (!gameOver) {
                    System.out.println("Trying for point... 🎲"); //

                    // Roll again
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    crapsRoll = die1 + die2;

                    System.out.println("Next Roll: Die 1 = " + die1 + ", Die 2 = " + die2 + ", Sum = " + crapsRoll); //

                    if (crapsRoll == thePoint) {
                        // Win
                        System.out.println("Made point and won! 🥳"); // [cite: 39]
                        gameOver = true;
                    } else if (crapsRoll == 7) {
                        // Loss
                        System.out.println("Got a seven and lost. 😭"); // [cite: 40]
                        gameOver = true;
                    }
                }
            }

            // 4. Prompt to Play Again
            System.out.println("Do you want to play again? (yes/no)"); //
            playAgain = scanner.nextLine();

        } while (playAgain.equalsIgnoreCase("yes")); // Loop continues if user enters 'yes'

        System.out.println("Thanks for playing!");
    }
}
