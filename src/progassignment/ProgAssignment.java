/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package progassignment;

import java.util.Scanner;

public class ProgAssignment {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Registration ===");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter SA cell number (+27...): ");
        String cellPhone = input.nextLine();

        LoginTab user = new LoginTab(username, password, cellPhone);

        String message = user.registerUser();
        System.out.println(message);

        if (LoginTab.checkUserName(username) &&
            LoginTab.checkPasswordComplexity(password) &&
            LoginTab.checkCellPhoneNumber(cellPhone)) {

            System.out.print("Enter first name: ");
            String firstName = input.nextLine();

            System.out.print("Enter last name: ");
            String lastName = input.nextLine();

            System.out.println("\n=== Login ===");

            System.out.print("Enter username: ");
            String loginUser = input.nextLine();

            System.out.print("Enter password: ");
            String loginPass = input.nextLine();

            boolean status = user.loginUser(loginUser, loginPass);
            System.out.println(user.returnLoginStatus(status, firstName, lastName));

            if (status) {

                // Load any previously stored messages from JSON file
                Message.loadStoredMessagesFromFile();

                System.out.println("\nWelcome to QuickChat.");

                System.out.print("How many messages would you like to send? ");
                int maxMessages = input.nextInt();
                input.nextLine();

                int sentCount = 0;

                while (true) {

                    System.out.println("\n=== MENU ===");
                    System.out.println("1) Send Messages");
                    System.out.println("2) Show recently sent messages");
                    System.out.println("3) Stored Messages");
                    System.out.println("4) Quit");

                    int option = input.nextInt();
                    input.nextLine();

                    // ── Option 1: Send a message ─────────────────────────────
                    if (option == 1) {

                        if (sentCount >= maxMessages) {
                            System.out.println("Message limit reached.");
                            continue;
                        }

                        System.out.print("Enter recipient number: ");
                        String recipient = input.nextLine();

                        System.out.print("Enter message: ");
                        String msgText = input.nextLine();

                        Message msg = new Message(sentCount, recipient, msgText);

                        System.out.println(msg.checkRecipientCell());

                        String lengthCheck = msg.checkMessageLength();
                        System.out.println(lengthCheck);

                        if (lengthCheck.equals("Message ready to send.")) {

                            System.out.println("\n1) Send Message");
                            System.out.println("2) Disregard Message");
                            System.out.println("3) Store Message");

                            int sendChoice = input.nextInt();
                            input.nextLine();

                            System.out.println(msg.sentMessage(sendChoice));

                            if (sendChoice == 1) {
                                sentCount++;
                                System.out.println("\n" + msg.printMessages());
                            }
                        }

                    // ── Option 2: Recently sent ──────────────────────────────
                    } else if (option == 2) {

                        System.out.println("Coming Soon.");

                    // ── Option 3: Stored Messages sub-menu ───────────────────
                    } else if (option == 3) {

                        System.out.println("\n=== STORED MESSAGES MENU ===");
                        System.out.println("a) Display sender and recipient of all stored messages");
                        System.out.println("b) Display the longest stored message");
                        System.out.println("c) Search by Message ID");
                        System.out.println("d) Search messages by recipient");
                        System.out.println("e) Delete a message using message hash");
                        System.out.println("f) Display full report");
                        System.out.print("Choose an option: ");

                        String subOption = input.nextLine().trim().toLowerCase();

                        switch (subOption) {

                            case "a":
                                System.out.println(
                                        Message.displaySentMessages());
                                break;

                            case "b":
                                System.out.println(
                                        Message.displayLongestMessage());
                                break;

                            case "c":
                                System.out.print("Enter Message ID to search: ");
                                String searchID = input.nextLine();
                                System.out.println(
                                        Message.searchByMessageID(searchID));
                                break;

                            case "d":
                                System.out.print("Enter recipient number: ");
                                String recipientSearch = input.nextLine();
                                System.out.println(
                                        Message.searchByRecipient(recipientSearch));
                                break;

                            case "e":
                                System.out.print("Enter message hash to delete: ");
                                String hash = input.nextLine();
                                System.out.println(
                                        Message.deleteByHash(hash));
                                break;

                            case "f":
                                System.out.println(Message.displayReport());
                                break;

                            default:
                                System.out.println("Invalid option.");
                        }

                    // ── Option 4: Quit ───────────────────────────────────────
                    } else if (option == 4) {

                        System.out.println("Total messages sent: " + sentCount);
                        System.out.println("Goodbye.");
                        break;

                    } else {
                        System.out.println("Invalid option.");
                    }
                }
            }
        }

        input.close();
    }
}
    

