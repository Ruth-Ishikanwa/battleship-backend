package be.kdg.battleship;

import be.kdg.battleship.domain.Board;
import be.kdg.battleship.domain.Turn;

import java.util.Scanner;
import java.util.UUID;

public class CommandLineGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final String EXIT_STRING = "quit"; // Define the string to end the loop
        boolean running = true;
        Board board = new Board( 10);
        board.showBoard();
        while (running) {
            System.out.println("Enter two numeric inputs between 0 and 9, or type \"" + EXIT_STRING + "\" to quit:");


            // Read the x input
            System.out.print("X coordinate: ");
            String input1 = scanner.nextLine();

            // Check if the user wants to quit
            if (input1.equalsIgnoreCase(EXIT_STRING)) {
                running = false;
                break;
            }

            // Read the y input
            System.out.print("Y coordinate: ");
            String input2 = scanner.nextLine();

            // Check if the user wants to quit
            if (input2.equalsIgnoreCase(EXIT_STRING)) {
                running = false;
                break;
            }

            try {
                // Parse the inputs to integers
                int xCoord = Integer.parseInt(input1);
                int yCoord = Integer.parseInt(input2);

                // Validate that the inputs are between 0 and 9
                if (xCoord >= 0 && xCoord <= 9 && yCoord >= 0 && yCoord <= 9) {
//                    board.takeTurn(new Turn(UUID.randomUUID(),xCoord, yCoord));
                    System.out.println();
                    board.showBoard();
                } else {
                    System.out.println("Both inputs must be numbers between 0 and 9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numeric values between 0 and 9, or type \"" + EXIT_STRING + "\" to quit.");
            }
        }
    }
}
