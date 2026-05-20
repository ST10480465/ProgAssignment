/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progassignment;

import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;

public class Message {

    private String messageID;
    private int numMessages;
    private String recipient;
    private String message;
    private String messageHash;

    private static int totalMessages = 0;
    private static String allMessages = "";

    // Constructor
    public Message(int numMessages, String recipient, String message) {

        this.numMessages = numMessages;
        this.recipient = recipient;
        this.message = message;

        generateMessageID();
        createMessageHash();
    }

    // Generate random 10 digit ID
    private void generateMessageID() {

        Random random = new Random();

        long number = 1000000000L + 
                (long)(random.nextDouble() * 9000000000L);

        messageID = String.valueOf(number);
    }

    // Check Message ID
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    // Recipient validation
    public String checkRecipientCell() {

        if (recipient.startsWith("+27") && recipient.length() <= 13) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    // Message validation
    public String checkMessageLength() {

        if (message.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = message.length() - 250;

            return "Message exceeds 250 characters by "
                    + excess +
                    ", please reduce the size.";
        }
    }

    // Create message hash
    public String createMessageHash() {

        String[] words = message.split(" ");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        messageHash =
                messageID.substring(0, 2)
                + ":" + numMessages
                + ":" + firstWord.toUpperCase()
                + lastWord.toUpperCase();

        return messageHash;
    }

    // Send / Store / Discard
    public String sentMessage(int choice) {

        switch(choice) {

            case 1:
                totalMessages++;

                allMessages += printMessages() + "\n";

                return "Message successfully sent.";

            case 2:
                return "Press 0 to delete the message.";

            case 3:
                storeMessage();
                return "Message successfully stored.";

            default:
                return "Invalid option.";
        }
    }

    // Print message details
    public String printMessages() {

        return "Message ID: " + messageID
                + "\nMessage Hash: " + messageHash
                + "\nRecipient: " + recipient
                + "\nMessage: " + message;
    }

    // Total messages
    public int returnTotalMessages() {
        return totalMessages;
    }

    // Store JSON
    public void storeMessage() {

        try {

            FileWriter file = new FileWriter("storedMessages.json", true);

            file.write("{\n");
            file.write("\"MessageID\":\"" + messageID + "\",\n");
            file.write("\"Hash\":\"" + messageHash + "\",\n");
            file.write("\"Recipient\":\"" + recipient + "\",\n");
            file.write("\"Message\":\"" + message + "\"\n");
            file.write("}\n");

            file.close();

        } catch(IOException e) {

            System.out.println("Error writing file.");
        }
    }

    // Getter
    public String getMessageHash() {
        return messageHash;
    }

    public String getMessageID() {
        return messageID;
    }
}
