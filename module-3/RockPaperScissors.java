/*
 * Name: Kelly Eseme
 * Date: 12/15/2026
 * Assignment: Module 3 - Rock-Paper-Scissors (CSD-320)
 *
 * Purpose: Play one round of Rock-Paper-Scissors against the computer and
 *          display both selections and the result.
 */
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    // Numbers used for each selection
    private static final int ROCK = 1;
    private static final int PAPER = 2;
    private static final int SCISSORS = 3;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        // The computer picks a random number: 1 (Rock), 2 (Paper), or 3 (Scissors)
        int computerChoice = random.nextInt(3) + 1;

        // Ask the user for a valid selection
        int userChoice = readUserChoice(input);

        // Show both selections and the result
        System.out.println();
        System.out.println("Computer selection: " + getChoiceName(computerChoice));
        System.out.println("Your selection: " + getChoiceName(userChoice));
        System.out.println("Result: " + determineResult(userChoice, computerChoice));

        input.close();
    }

    // Keep asking until the user enters 1, 2, or 3
    public static int readUserChoice(Scanner input) {
        while (true) {
            System.out.print("Enter 1 for Rock, 2 for Paper, or 3 for Scissors: ");
            try {
                int choice = input.nextInt();
                if (choice >= ROCK && choice <= SCISSORS) {
                    return choice;
                }
                System.out.println("Error: " + choice + " is not a valid choice. Please enter 1, 2, or 3.");
            } catch (InputMismatchException e) {
                // Report the problem on the console, then clear the bad entry
                System.out.println("Error: please enter a whole number (1, 2, or 3).");
                input.nextLine();
            }
        }
    }

    // Convert a selection number into its name
    public static String getChoiceName(int choice) {
        switch (choice) {
            case ROCK:
                return "Rock";
            case PAPER:
                return "Paper";
            default:
                return "Scissors";
        }
    }

    // Rock beats Scissors, Scissors beats Paper, Paper beats Rock
    public static String determineResult(int userChoice, int computerChoice) {
        if (userChoice == computerChoice) {
            return "It's a tie!";
        }

        boolean userWins = (userChoice == ROCK && computerChoice == SCISSORS)
                || (userChoice == PAPER && computerChoice == ROCK)
                || (userChoice == SCISSORS && computerChoice == PAPER);

        if (userWins) {
            return "You win!";
        }
        return "The computer wins!";
    }
}