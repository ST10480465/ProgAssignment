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

        // ONLY continue if login successful
        if (status) {

            System.out.println("\nWelcome to QuickChat.");

            System.out.print("How many messages would you like to send? ");
            int maxMessages = input.nextInt();
            input.nextLine();

            int sentCount = 0;

            while (true) {

                System.out.println("\n=== MENU ===");
                System.out.println("1) Send Messages");
                System.out.println("2) Show recently sent messages");
                System.out.println("3) Quit");

                int option = input.nextInt();
                input.nextLine();

                if (option == 1) {

                    if (sentCount >= maxMessages) {

                        System.out.println("Message limit reached.");
                        continue;
                    }

                    System.out.print("Enter recipient number: ");
                    String recipient = input.nextLine();

                    System.out.print("Enter message: ");
                    String msgText = input.nextLine();

                    Message msg = new Message(
                            sentCount,
                            recipient,
                            msgText);

                    System.out.println(msg.checkRecipientCell());

                    String lengthCheck = msg.checkMessageLength();
                    System.out.println(lengthCheck);

                    if (lengthCheck.equals("Message ready to send.")) {

                        System.out.println("\n1) Send Message");
                        System.out.println("2) Disregard Message");
                        System.out.println("3) Store Message");

                        int sendChoice = input.nextInt();
                        input.nextLine();

                        System.out.println(
                                msg.sentMessage(sendChoice));

                        if (sendChoice == 1) {

                            sentCount++;

                            System.out.println(
                                    "\n" + msg.printMessages());
                        }
                    }

                } else if (option == 2) {

                    System.out.println("Coming Soon.");

                } else if (option == 3) {

                    System.out.println(
                            "Total messages sent: "
                            + sentCount);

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
    

