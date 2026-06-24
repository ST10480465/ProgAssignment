/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progassignment;

import org.junit.Test;
import static org.junit.Assert.*;

public class MessageTest {

    @Test
    public void testMessageLengthSuccess() {

        Message msg = new Message(
                0,
                "+27718693002",
                "Hi Mike, can you join us for dinner tonight?");

        assertEquals(
                "Message ready to send.",
                msg.checkMessageLength());
    }

    @Test
    public void testMessageLengthFail() {

        String longMessage = "a".repeat(260);

        Message msg = new Message(
                0,
                "+27718693002",
                longMessage);

        assertTrue(
                msg.checkMessageLength()
                .contains("Message exceeds 250 characters"));
    }

    @Test
    public void testRecipientSuccess() {

        Message msg = new Message(
                0,
                "+27718693002",
                "Hello");

        assertEquals(
                "Cell phone number successfully captured.",
                msg.checkRecipientCell());
    }

    @Test
    public void testRecipientFail() {

        Message msg = new Message(
                0,
                "0812345678",
                "Hello");

        assertEquals(
                "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                msg.checkRecipientCell());
    }

    @Test
    public void testMessageHash() {

        Message msg = new Message(
                0,
                "+27718693002",
                "Hi Mike, can you join us for dinner tonight?");

        String hash = msg.getMessageHash();

        assertTrue(hash.contains(":0:HITONIGHT?"));
    }

    @Test
    public void testSentMessage() {

        Message msg = new Message(
                0,
                "+27718693002",
                "Hello");

        assertEquals(
                "Message successfully sent.",
                msg.sentMessage(1));
    }

    @Test
    public void testDiscardMessage() {

        Message msg = new Message(
                0,
                "+27718693002",
                "Hello");

        assertEquals(
                "Press 0 to delete the message.",
                msg.sentMessage(2));
    }

    @Test
    public void testStoreMessage() {

        Message msg = new Message(
                0,
                "+27718693002",
                "Hello");

        assertEquals(
                "Message successfully stored.",
                msg.sentMessage(3));
    }
}
