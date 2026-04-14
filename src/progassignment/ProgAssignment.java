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

        //login
        LoginTab user = new LoginTab(username, password, cellPhone);

        // Register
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
        }

        input.close();
    }
}
    

