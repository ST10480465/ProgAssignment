/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package progassignment;

import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTabTest {

    // Username
    @Test
    public void testUsernameCorrect() {
        assertTrue(LoginTab.checkUserName("kyl_1"));
    }

    @Test
    public void testUsernameIncorrect() {
        assertFalse(LoginTab.checkUserName("kyle!!!!!!!"));
    }

    // Password
    @Test
    public void testPasswordCorrect() {
        assertTrue(LoginTab.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    @Test
    public void testPasswordIncorrect() {
        assertFalse(LoginTab.checkPasswordComplexity("password"));
    }

    // CellPhone
    @Test
    public void testCellCorrect() {
        assertTrue(LoginTab.checkCellPhoneNumber("+27838968976"));
    }

    @Test
    public void testCellIncorrect() {
        assertFalse(LoginTab.checkCellPhoneNumber("08966553"));
    }

    // Login
    @Test
    public void testLoginSuccess() {
        LoginTab user = new LoginTab("kyl_1", "Password1!", "+27838968976");
        assertTrue(user.loginUser("kyl_1", "Password1!"));
    }

    @Test
    public void testLoginFail() {
        LoginTab user = new LoginTab("kyl_1", "Password1!", "+27838968976");
        assertFalse(user.loginUser("wrong", "wrong"));
    }
}
