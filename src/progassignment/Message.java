/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progassignment;

import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

/**
 * Message class handles creation, validation, sending, storing,
 * and retrieval of chat messages in the QuickChat application.
 *
 * JSON storage approach adapted from:
 * Baeldung (2023). Writing to a File in Java. Available at:
 * https://www.baeldung.com/java-write-to-file [Accessed 20 June 2026]
 */
public class Message {

    private String messageID;
    private int numMessages;
    private String recipient;
    private String message;
    private String messageHash;

    // ── Static arrays for Part 3 ──────────────────────────────────────────────
    private static ArrayList<String> sentMessages       = new ArrayList<>();
    private static ArrayList<String> sentRecipients     = new ArrayList<>();

    private static ArrayList<String> disregardedMessages   = new ArrayList<>();
    private static ArrayList<String> disregardedRecipients = new ArrayList<>();

    private static ArrayList<String> storedMessages    = new ArrayList<>();
    private static ArrayList<String> storedRecipients  = new ArrayList<>();

    private static ArrayList<String> messageHashes = new ArrayList<>();
    private static ArrayList<String> messageIDs    = new ArrayList<>();

    private static int totalMessages = 0;

    // ── Constructor ───────────────────────────────────────────────────────────
    public Message(int numMessages, String recipient, String message) {
        this.numMessages = numMessages;
        this.recipient   = recipient;
        this.message     = message;
        generateMessageID();
        createMessageHash();
    }

    // ── ID generation ─────────────────────────────────────────────────────────
    private void generateMessageID() {
        Random random = new Random();
        long number = 1000000000L + (long)(random.nextDouble() * 9000000000L);
        messageID = String.valueOf(number);
    }

    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    // ── Recipient validation ──────────────────────────────────────────────────
    public String checkRecipientCell() {
        if (recipient.startsWith("+27") && recipient.length() <= 13) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    // ── Message length validation ─────────────────────────────────────────────
    public String checkMessageLength() {
        if (message.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = message.length() - 250;
            return "Message exceeds 250 characters by " + excess
                    + ", please reduce the size.";
        }
    }

    // ── Hash creation ─────────────────────────────────────────────────────────
    public String createMessageHash() {
        String[] words = message.split(" ");
        String firstWord = words[0];
        String lastWord  = words[words.length - 1];
        messageHash = messageID.substring(0, 2)
                + ":" + numMessages
                + ":" + firstWord.toUpperCase()
                + lastWord.toUpperCase();
        return messageHash;
    }

    // ── Send / Discard / Store ────────────────────────────────────────────────
    public String sentMessage(int choice) {
        switch (choice) {
            case 1:
                totalMessages++;
                sentMessages.add(message);
                sentRecipients.add(recipient);
                messageHashes.add(messageHash);
                messageIDs.add(messageID);
                return "Message successfully sent.";

            case 2:
                disregardedMessages.add(message);
                disregardedRecipients.add(recipient);
                return "Press 0 to delete the message.";

            case 3:
                storeMessage();
                storedMessages.add(message);
                storedRecipients.add(recipient);
                messageHashes.add(messageHash);
                messageIDs.add(messageID);
                return "Message successfully stored.";

            default:
                return "Invalid option.";
        }
    }

    // ── Print single message details ──────────────────────────────────────────
    public String printMessages() {
        return "Message ID: "   + messageID
             + "\nMessage Hash: " + messageHash
             + "\nRecipient: "    + recipient
             + "\nMessage: "      + message;
    }

    public int returnTotalMessages() {
        return totalMessages;
    }

    // ── JSON storage ──────────────────────────────────────────────────────────
    /**
     * Stores message as a JSON object appended to storedMessages.json.
     * FileWriter append mode: https://docs.oracle.com/javase/8/docs/api/java/io/FileWriter.html
     */
    public void storeMessage() {
        try {
            FileWriter file = new FileWriter("storedMessages.json", true);
            file.write("{\n");
            file.write("  \"MessageID\": \""  + messageID   + "\",\n");
            file.write("  \"Hash\": \""        + messageHash + "\",\n");
            file.write("  \"Recipient\": \""   + recipient   + "\",\n");
            file.write("  \"Message\": \""     + message     + "\"\n");
            file.write("}\n");
            file.close();
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    // ── Read JSON file into storedMessages array ──────────────────────────────
    /**
     * Reads the storedMessages.json file line by line and populates
     * the storedMessages and storedRecipients arrays.
     *
     * BufferedReader approach from:
     * Oracle (2023). Class BufferedReader. Available at:
     * https://docs.oracle.com/javase/8/docs/api/java/io/BufferedReader.html
     * [Accessed 20 June 2026]
     */
    public static void loadStoredMessagesFromFile() {
        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader("storedMessages.json"));
            String line;
            String currentRecipient = "";
            String currentMessage   = "";

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.startsWith("\"Recipient\"")) {
                    // Extract value between the quotes after the colon
                    currentRecipient = line.split(":")[1]
                            .replace("\"", "")
                            .replace(",", "")
                            .trim();
                }
                if (line.startsWith("\"Message\"")) {
                    currentMessage = line.substring(line.indexOf(":") + 1)
                            .replace("\"", "")
                            .replace(",", "")
                            .trim();
                }
                // End of one JSON object — save and reset
                if (line.equals("}")) {
                    if (!currentMessage.isEmpty()) {
                        storedMessages.add(currentMessage);
                        storedRecipients.add(currentRecipient);
                    }
                    currentRecipient = "";
                    currentMessage   = "";
                }
            }
            reader.close();
            System.out.println("Stored messages loaded from file.");
        } catch (IOException e) {
            System.out.println("No stored messages file found.");
        }
    }

    // ═════════════════════════════════════════════════════════════════════════
    //  PART 3 — Array feature methods
    // ═════════════════════════════════════════════════════════════════════════

    /**
     * Returns all sent messages with their recipients for display.
     */
    public static String displaySentMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        }
        StringBuilder sb = new StringBuilder("=== Sent Messages ===\n");
        for (int i = 0; i < sentMessages.size(); i++) {
            sb.append("Recipient: ").append(sentRecipients.get(i))
              .append(" | Message: ").append(sentMessages.get(i))
              .append("\n");
        }
        return sb.toString();
    }

    /**
     * Finds and returns the longest message across sent and stored arrays.
     */
    public static String displayLongestMessage() {
        ArrayList<String> all = new ArrayList<>();
        all.addAll(sentMessages);
        all.addAll(storedMessages);

        if (all.isEmpty()) {
            return "No messages available.";
        }

        String longest = "";
        for (String msg : all) {
            if (msg.length() > longest.length()) {
                longest = msg;
            }
        }
        return "Longest message: \"" + longest + "\"";
    }

    /**
     * Searches for a message by message ID and returns the matching
     * recipient and message text.
     */
    public static String searchByMessageID(String searchID) {
        for (int i = 0; i < messageIDs.size(); i++) {
            if (messageIDs.get(i).equals(searchID)) {
                // Find matching message from sent or stored
                String foundMsg = "";
                if (i < sentMessages.size()) {
                    foundMsg = sentMessages.get(i);
                } else {
                    foundMsg = storedMessages.get(i - sentMessages.size());
                }
                return "Recipient: " + sentRecipients.get(i)
                     + "\nMessage: " + foundMsg;
            }
        }
        return "Message ID not found.";
    }

    /**
     * Returns all sent and stored messages for a given recipient number.
     */
    public static String searchByRecipient(String recipientNumber) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < sentMessages.size(); i++) {
            if (sentRecipients.get(i).equals(recipientNumber)) {
                sb.append("\"").append(sentMessages.get(i)).append("\"\n");
            }
        }
        for (int i = 0; i < storedMessages.size(); i++) {
            if (storedRecipients.get(i).equals(recipientNumber)) {
                sb.append("\"").append(storedMessages.get(i)).append("\"\n");
            }
        }

        if (sb.length() == 0) {
            return "No messages found for recipient: " + recipientNumber;
        }
        return sb.toString().trim();
    }

    /**
     * Deletes a message using its message hash.
     * Searches sent and stored arrays.
     */
    public static String deleteByHash(String hash) {
        for (int i = 0; i < messageHashes.size(); i++) {
            if (messageHashes.get(i).equals(hash)) {
                String deletedMsg;

                // Determine which list to remove from
                if (i < sentMessages.size()) {
                    deletedMsg = sentMessages.get(i);
                    sentMessages.remove(i);
                    sentRecipients.remove(i);
                } else {
                    int storedIdx = i - sentMessages.size();
                    deletedMsg = storedMessages.get(storedIdx);
                    storedMessages.remove(storedIdx);
                    storedRecipients.remove(storedIdx);
                }

                messageHashes.remove(i);
                messageIDs.remove(i);

                return "Message: \"" + deletedMsg
                        + "\" successfully deleted.";
            }
        }
        return "Message hash not found.";
    }

    /**
     * Displays a full report of all sent and stored messages including
     * hash, recipient, and message text.
     */
    public static String displayReport() {
        StringBuilder sb = new StringBuilder(
                "======= Message Report =======\n");

        sb.append("--- Sent Messages ---\n");
        for (int i = 0; i < sentMessages.size(); i++) {
            sb.append("Hash: ").append(
                            i < messageHashes.size() ? messageHashes.get(i) : "N/A")
              .append(" | Recipient: ").append(sentRecipients.get(i))
              .append(" | Message: ").append(sentMessages.get(i))
              .append("\n");
        }

        sb.append("--- Stored Messages ---\n");
        for (int i = 0; i < storedMessages.size(); i++) {
            sb.append("Recipient: ").append(storedRecipients.get(i))
              .append(" | Message: ").append(storedMessages.get(i))
              .append("\n");
        }

        sb.append("--- Disregarded Messages ---\n");
        for (int i = 0; i < disregardedMessages.size(); i++) {
            sb.append("Recipient: ").append(disregardedRecipients.get(i))
              .append(" | Message: ").append(disregardedMessages.get(i))
              .append("\n");
        }

        sb.append("==============================");
        return sb.toString();
    }

    // ── Static array population (for unit tests / pre-loading) ───────────────

    /**
     * Directly adds a message to the sent array — used for unit test setup.
     */
    public static void addSentMessage(String msg, String recipient) {
        sentMessages.add(msg);
        sentRecipients.add(recipient);
    }

    public static void addStoredMessage(String msg, String recipient) {
        storedMessages.add(msg);
        storedRecipients.add(recipient);
    }

    public static void addDisregardedMessage(String msg, String recipient) {
        disregardedMessages.add(msg);
        disregardedRecipients.add(recipient);
    }

    public static void addMessageHash(String hash) {
        messageHashes.add(hash);
    }

    public static void addMessageID(String id) {
        messageIDs.add(id);
    }

    /** Clears all static arrays — call between unit tests. */
    public static void clearAll() {
        sentMessages.clear();
        sentRecipients.clear();
        disregardedMessages.clear();
        disregardedRecipients.clear();
        storedMessages.clear();
        storedRecipients.clear();
        messageHashes.clear();
        messageIDs.clear();
        totalMessages = 0;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public String getMessageHash() { return messageHash; }
    public String getMessageID()   { return messageID;   }

    public static ArrayList<String> getSentMessages()       { return sentMessages;       }
    public static ArrayList<String> getStoredMessages()     { return storedMessages;     }
    public static ArrayList<String> getDisregardedMessages(){ return disregardedMessages;}
    public static ArrayList<String> getMessageHashes()      { return messageHashes;      }
    public static ArrayList<String> getMessageIDs()         { return messageIDs;         }
}
