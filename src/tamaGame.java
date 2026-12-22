import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * @Author Elizabeth Sutherland
 */

/**
 * Executes one round of the tamaGame. Allows user to name their cat, and repeatedly asks them to answer
 * multiplication questions, incrementing stats if they answer correctly. At times, a calamity will be imposed,
 * causing the cat's stats to decrease. When all stats equal 5, the game is over and the player has won.
 */

public class tamaGame {
    public static void main (String[] args) {
        Random rand = new Random();
        int first = 0;
        int second = 0;


        // Prints out a friendly-looking cat
        System.out.println(" /\\_/\\");
        System.out.println("( o.o )");
        System.out.println(" > ^ <");

        // User names their tamaCat.
        Scanner in = new Scanner(System.in);
        System.out.println("Welcome to tamaMath! What do you want to name your cat?");
        cat c = new cat(in.next());
        System.out.println("Great choice!");


        // Multiplication questions are asked until all stats are full.
        boolean done = false;
        while (!done) {
            boolean valid = false;

            // Grabs a pair of numbers that hasn't been used before
            while(!valid) {
                first = rand.nextInt(12) + 1;
                second = rand.nextInt(12) + 1;

                // If generated pair of numbers hasn't been used before, use it.
                if (c.checkIfUsed(first, second) == false) {
                    valid = true;
                }
            }

            // Prompts user to input their answer to the multiplication question.
            System.out.println();
            System.out.println("What is " + first + " x " + second + "?");
            int answer = in.nextInt();

            // If answer is incorrect, no penalty is applied and the correct answer is revealed.
            if (answer != first * second) {
                System.out.println("Better luck next time! The answer was " + (first * second) + ".");

            // If answer is correct, stats are updated, displayed, and "marked out".
            } else {
                System.out.println("Correct!");
                System.out.println();
                c.updateStats();
                c.displayStats();
                c.markOut(first, second);
            }
            // Calamity may or may not be imposed.
            c.imposeCalamity();

            // Once all stats are full, the game is finished.
            if (c.allStatsFull()) {
                done = true;
            }
        }

    }



}
