import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

/**
 * ---------------------------------------------------------
 * ChatBotEngine.java
 * ---------------------------------------------------------
 * Contains the chatbot's knowledge base and
 * processes user queries.
 * ---------------------------------------------------------
 */

public class ChatBotEngine {

    // Knowledge Base
    private HashMap<String, String> knowledgeBase;

    /**
     * Constructor
     */
    public ChatBotEngine() {

        knowledgeBase = new HashMap<>();

        // Greetings
        knowledgeBase.put("hello", "Hello! How can I help you today?");
        knowledgeBase.put("hi", "Hi! Nice to meet you.");
        knowledgeBase.put("hey", "Hey there!");

        // Java
        knowledgeBase.put("what is java",
                "Java is an object-oriented programming language used to build desktop, web and enterprise applications.");

        knowledgeBase.put("who created java",
                "Java was created by James Gosling at Sun Microsystems in 1995.");

        knowledgeBase.put("oops",
                "OOP stands for Object-Oriented Programming. Its four pillars are Encapsulation, Inheritance, Polymorphism and Abstraction.");

        // Internship
        knowledgeBase.put("internship",
                "This chatbot was developed as part of the Horizon TechX Java Internship.");

        // Help
        knowledgeBase.put("help",
                "You can ask me about Java, OOP, date, time, motivation or tell me to crack a joke.");
    }

    /**
     * Returns chatbot response
     *
     * @param input User input
     * @return Bot response
     */
    public String getResponse(String input) {

        input = input.trim().toLowerCase();

        // Exact match
        if (knowledgeBase.containsKey(input)) {
            return knowledgeBase.get(input);
        }

        // Date
        if (input.contains("date")) {

            LocalDate date = LocalDate.now();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd MMMM yyyy");

            return "Today's Date : " + date.format(formatter);
        }

        // Time
        if (input.contains("time")) {

            LocalTime time = LocalTime.now();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("hh:mm a");

            return "Current Time : " + time.format(formatter);
        }

        // Joke
        if (input.contains("joke")) {

            return "Why do Java developers wear glasses?\nBecause they don't C# 😂";
        }

        // Motivation
        if (input.contains("motivate")
                || input.contains("motivation")) {

            return "Success is the sum of small efforts repeated every day.";
        }

        // Thank You
        if (input.contains("thank")) {

            return "You're welcome! 😊";
        }

        // Name
        if (input.contains("your name")) {

            return "I'm Mithu, an AI assistant created by Ansh using Core Java.";
        }

        // Default
        return "Sorry, I don't understand that.\nType 'help' to see what you can ask.";
    }
}