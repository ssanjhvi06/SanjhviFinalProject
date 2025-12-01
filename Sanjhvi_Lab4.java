/* 
COSC 111 LAB 4--high/low guessing game
@author SANJHVI 
@date September 30th ,2025
@version Fall 2025
The objectives of this program are keeping a while loop running until
the user guesses the number chosen by the program.
*
A random number between 1 and 10 (inclusive) will be chosen.
*
The user will then be repeatedly prompted to guess the chosen number,
with a hint (too high or too low) until the chosen number is guessed.
* When the user guesses the randomly chosen number, the loop ends, and
 a congratulations message will appear, and the whole program will terminate.
*/

import java.util.Random;
import java.util.Scanner;

public class Sanjhvi_Lab4 {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        Random random = new Random();

        boolean gameActive = true;
        int guessNumber = random.nextInt(10) + 1;
        int usersGuess;

        // The Heading
        System.out.println("========High Low Guessing Game========");
        System.out.println("========By Sanjhvi========");

        // The main loop
        while (gameActive) {
            System.out.println("Enter your guess: ");
            usersGuess = kb.nextInt();

            // if statement

            if (usersGuess > guessNumber) {
                System.out.println("Too High!!");
            } else if (usersGuess < guessNumber) {
                System.out.println("Too Low!!");
            } else {
                gameActive = false;
                System.out.println("==============================");
                System.out.println("The random number was " + guessNumber + ". You guessed correctly!!");
                System.out.println("Thank you for playing!");

            }
        }

        kb.close();
    }

}
