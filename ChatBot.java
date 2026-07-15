/**
 * ---------------------------------------------------------
 * ChatBot.java
 * ---------------------------------------------------------
 * Represents the chatbot.
 * Stores chatbot information and displays
 * welcome and goodbye messages.
 * ---------------------------------------------------------
 */

public class ChatBot {

    // Chatbot details
    private String botName;
    private String version;

    /**
     * Constructor
     *
     * @param botName Name of the chatbot
     * @param version Version of the chatbot
     */
    public ChatBot(String botName, String version) {
        this.botName = botName;
        this.version = version;
    }

    /**
     * Displays welcome message
     */
    public void greetUser() {

        System.out.println();
        System.out.println("==============================================");
        System.out.println("        Ansh AI CHATBOT");
        System.out.println("==============================================");
        System.out.println("Bot Name : " + botName);
        System.out.println("Version  : " + version);
        System.out.println("----------------------------------------------");
        System.out.println("Hello! 👋");
        System.out.println("I'm " + botName + ".");
        System.out.println("Ask me anything about Java or general queries.");
        System.out.println("Type 'help' to see available commands.");
        System.out.println("Type 'exit' anytime to end the chat.");
        System.out.println("==============================================");
        System.out.println();
    }

    /**
     * Displays goodbye message
     */
    public void goodbye() {

        System.out.println();
        System.out.println("==============================================");
        System.out.println("Thank you for chatting!");
        System.out.println("Have a wonderful day. 😊");
        System.out.println("==============================================");
    }

    /**
     * Getter for bot name
     */
    public String getBotName() {
        return botName;
    }

    /**
     * Setter for bot name
     */
    public void setBotName(String botName) {
        this.botName = botName;
    }

    /**
     * Getter for version
     */
    public String getVersion() {
        return version;
    }

    /**
     * Setter for version
     */
    public void setVersion(String version) {
        this.version = version;
    }
}