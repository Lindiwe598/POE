/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chat_app;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Student
 * ST10537613
 */
public class Message {
    
     private String messageID;
    private String recipientCell;
    private String messageText;
    private int messageNumber;

    // Stores sent messages while program is running
    private static List<Message> sentMessages = new ArrayList<>();

    public Message(String messageID, String recipientCell, String messageText) {
        this.messageID = messageID;
        this.recipientCell = recipientCell;
        this.messageText = messageText;
        this.messageNumber = messageNumber;
    }

    /*
     * Ensures message ID is not more than 10 characters
     */
    public boolean checkMessageID(String messageID1) {
        return messageID.length() <= 10;
    }

    /*
     * Ensures recipient number starts with a country code
     * and is not more than 10 characters long
     */
    public String checkRecipientCell(String recipientCell1) {

        if (recipientCell.startsWith("+")
                && recipientCell.length() <= 10) {
            return "Cell number successfully captured.";
        }

        return "Cell number is incorrectly formatted.";
    }

    /*
     * Creates and returns message hash
     * Format:
     * first 2 chars of ID : message number :
     * first word + last word
     */
    public String createMessageHash(String messageID1, String messageText1) {

        String firstTwo =
                messageID.length() >= 2
                        ? messageID.substring(0, 2)
                        : messageID;

        String[] words = messageText.trim().split("\\s+");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        String hash = firstTwo + ":" + messageNumber + ":" + firstWord + lastWord;

        return hash.toUpperCase();
    }

    /*
     * Allows user action:
     * Send
     * Store
     * Discard
     */
    public String sentMessage(String option) {

        switch (option.toLowerCase()) {

            case "send":
                sentMessages.add(this);
                return "Message successfully sent.";

            case "store":
                storeMessage();
                return "Message successfully stored.";

            case "discard":
                return "Message discarded.";

            default:
                return "Invalid option selected.";
        }
    }

    /*
     * Returns all messages sent during runtime
     */
    public static String printMessages() {

        if (sentMessages.isEmpty()) {
            return "No messages sent.";
        }

        StringBuilder output = new StringBuilder();

        for (Message msg : sentMessages) {

            output.append("Message ID: ")
                    .append(msg.messageID)
                    .append("\n");

            output.append("Recipient: ")
                    .append(msg.recipientCell)
                    .append("\n");

            output.append("Message: ")
                    .append(msg.messageText)
                    .append("\n");

            output.append("Hash: ")
                    .append(msg.createMessageHash(messageID, messageText))
                    .append("\n\n");
        }

        return output.toString();
    }

    /*
     * Returns total messages sent
     */
    public static int returnTotalMessages() {
        return sentMessages.size();
    }

    /*
     * Stores message in JSON format
     */
    public void storeMessage() {

        String json =
                "{\n" +
                "\"messageID\":\"" + messageID + "\",\n" +
                "\"recipient\":\"" + recipientCell + "\",\n" +
                "\"message\":\"" + messageText + "\",\n" +
                "\"hash\":\"" + createMessageHash(messageID, messageText) + "\"\n" +
                "}";

        try (FileWriter writer =
                     new FileWriter("messages.json", true)) {

            writer.write(json);
            writer.write(System.lineSeparator());

        } catch (IOException e) {
            System.out.println(
                    "Error storing message: "
                            + e.getMessage());
        }
    }
  
}
     
        
  
        
        
       
    

