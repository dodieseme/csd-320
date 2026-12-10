/*
 * Name: Kelly Eseme
 * Date: 12/09/2026
 * Assignment: Module 2 - Water Heating Energy Calculator (CSD-320)
 *
 * Purpose: Calculate the energy in Joules needed to heat water from an initial
 *          temperature to a final temperature.
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class WaterHeatingEnergy {

    // Specific heat of water: Joules needed to raise 1 kg of water by 1 degree Celsius
    private static final double SPECIFIC_HEAT_OF_WATER = 4184;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Ask the user for the three values the formula needs
        double waterMass = readPositiveNumber(input, "Enter the amount of water in kilograms: ");
        double initialTemperature = readNumber(input, "Enter the initial temperature in Celsius: ");
        double finalTemperature = readNumber(input, "Enter the final temperature in Celsius: ");

        double energyInJoules = calculateEnergy(waterMass, initialTemperature, finalTemperature);

        // printf avoids scientific notation (like 2.2E7) for large results
        System.out.printf("The energy needed to heat the water is %.2f Joules.%n", energyInJoules);

        input.close();
    }

    // Q = waterMass * (finalTemperature - initialTemperature) * 4184
    public static double calculateEnergy(double waterMass, double initialTemperature, double finalTemperature) {
        return waterMass * (finalTemperature - initialTemperature) * SPECIFIC_HEAT_OF_WATER;
    }

    // Show the prompt and keep asking until the user enters a valid number
    public static double readNumber(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return input.nextDouble();
            } catch (InputMismatchException e) {
                // Report the problem on the console, then clear the bad entry
                System.out.println("Error: please enter a number, for example 55.5");
                input.nextLine();
            }
        }
    }

    // Same as readNumber, but the number must be greater than zero (a mass cannot be zero or negative)
    public static double readPositiveNumber(Scanner input, String prompt) {
        double value = readNumber(input, prompt);
        while (value <= 0) {
            System.out.println("Error: the amount of water must be greater than zero.");
            value = readNumber(input, prompt);
        }
        return value;
    }
}