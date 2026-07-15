import java.util.Scanner;

/**
 * ---------------------------------------------------------
 * Main.java
 * ---------------------------------------------------------
 * Entry point of the Horizon AI ChatBot application.
 * ---------------------------------------------------------
 */

public class Main {

    public static void main(String[] args) {

        // Create chatbot
        ChatBot bot = new ChatBot("MithuBot", "v1.0");

        // Create chatbot engine
        ChatBotEngine engine = new ChatBotEngine();

        // Scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Display welcome message
        bot.greetUser();

        String userInput;

        // Chat loop
        while (true) {

            System.out.print("\nYou : ");
            userInput = scanner.nextLine();

            // Exit condition
            if (userInput.equalsIgnoreCase("exit")) {
                bot.goodbye();
                break;
            }

            // Empty input
            if (userInput.trim().isEmpty()) {
                System.out.println("Bot : Please enter a message.");
                continue;
            }

            // Get response from engine
            String response = engine.getResponse(userInput);

            // Display response
            System.out.println("\nBot : " + response);
        }

        scanner.close();
    }
}