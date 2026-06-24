/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progassignment;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class MessageArrayTest {
     @Before
    public void setUp() {
        Message.clearAll();
 
        // Sent messages
        Message.addSentMessage("Did you get the cake?",  "+27834557896");
        Message.addSentMessage("It is dinner time !",    "0838884567");
        Message.addMessageHash("00:0:DIDCAKE?");
        Message.addMessageHash("00:1:ITTIME!");
        Message.addMessageID("0000000001");
        Message.addMessageID("0000000004");
 
        // Stored messages
        Message.addStoredMessage(
                "Where are you? You are late! I have asked you to be on time.",
                "+27838884567");
        Message.addStoredMessage(
                "Ok, I am leaving without you.",
                "+27838884567");
 
        // Disregarded
        Message.addDisregardedMessage(
                "Yohoooo, I am at your gate.",
                "+27834484567");
    }
 
    // ── 1. Sent array correctly populated ─────────────────────────────────────
 
    @Test
    public void testSentArrayPopulated() {
        assertEquals(2, Message.getSentMessages().size());
    }
 
    @Test
    public void testSentArrayContainsMessage1() {
        assertEquals("Did you get the cake?",
                Message.getSentMessages().get(0));
    }
 
    @Test
    public void testSentArrayContainsMessage4() {
        assertEquals("It is dinner time !",
                Message.getSentMessages().get(1));
    }
 
    // ── 2. Display longest message ─────────────────────────────────────────────
    // Expected: "Where are you? You are late! I have asked you to be on time."
    // (74 chars — longest across sent + stored)
 
    @Test
    public void testLongestMessage() {
        String result = Message.displayLongestMessage();
        assertTrue("Should contain the longest message",
                result.contains(
                "Where are you? You are late! I have asked you to be on time."));
    }
 
    // ── 3. Search by message ID ────────────────────────────────────────────────
    // Test Data: message 4, recipient "0838884567", message "It is dinner time !"
 
    @Test
    public void testSearchByMessageIDFound() {
        String result = Message.searchByMessageID("0000000004");
        assertTrue("Should return the message for that ID",
                result.contains("It is dinner time !"));
    }
 
    @Test
    public void testSearchByMessageIDNotFound() {
        String result = Message.searchByMessageID("9999999999");
        assertEquals("Message ID not found.", result);
    }
 
    // ── 4. Search all messages for a particular recipient ─────────────────────
    // Test Data: +27838884567
    // Expected: both stored messages for that recipient
 
    @Test
    public void testSearchByRecipientFound() {
        String result = Message.searchByRecipient("+27838884567");
        assertTrue("Should contain first stored message",
                result.contains(
                "Where are you? You are late! I have asked you to be on time."));
        assertTrue("Should contain second stored message",
                result.contains("Ok, I am leaving without you."));
    }
 
    @Test
    public void testSearchByRecipientNotFound() {
        String result = Message.searchByRecipient("+27000000000");
        assertTrue(result.contains("No messages found for recipient"));
    }
 
    // ── 5. Delete message using message hash ──────────────────────────────────
    // Test Data: Message 2 hash — "00:0:DIDCAKE?" (first in hashes list)
 
    @Test
    public void testDeleteByHashSuccess() {
        String result = Message.deleteByHash("00:0:DIDCAKE?");
        assertTrue("Should confirm deletion",
                result.contains("successfully deleted"));
        assertTrue("Should name the deleted message",
                result.contains("Did you get the cake?"));
    }
 
    @Test
    public void testDeleteByHashRemovesFromArray() {
        Message.deleteByHash("00:0:DIDCAKE?");
        assertFalse("Deleted message should no longer be in array",
                Message.getSentMessages().contains("Did you get the cake?"));
    }
 
    @Test
    public void testDeleteByHashNotFound() {
        String result = Message.deleteByHash("FAKEHASH");
        assertEquals("Message hash not found.", result);
    }
 
    // ── 6. Display report ─────────────────────────────────────────────────────
 
    @Test
    public void testDisplayReportContainsSent() {
        String report = Message.displayReport();
        assertTrue("Report should list sent messages",
                report.contains("Did you get the cake?"));
        assertTrue("Report should list second sent message",
                report.contains("It is dinner time !"));
    }
 
    @Test
    public void testDisplayReportContainsStored() {
        String report = Message.displayReport();
        assertTrue("Report should list stored messages",
                report.contains(
                "Where are you? You are late! I have asked you to be on time."));
    }
 
    @Test
    public void testDisplayReportContainsDisregarded() {
        String report = Message.displayReport();
        assertTrue("Report should list disregarded messages",
                report.contains("Yohoooo, I am at your gate."));
    }
 
    // ── 7. Stored array correctly populated ───────────────────────────────────
 
    @Test
    public void testStoredArrayPopulated() {
        assertEquals(2, Message.getStoredMessages().size());
    }
 
    @Test
    public void testDisregardedArrayPopulated() {
        assertEquals(1, Message.getDisregardedMessages().size());
        assertEquals("Yohoooo, I am at your gate.",
                Message.getDisregardedMessages().get(0));
    }
}
