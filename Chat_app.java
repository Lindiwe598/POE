/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chat_app;

import java.util.Scanner;

/**
 *
 * @author Student ST10537613
 */
public class Chat_app {

    public static void main(String[] args, int option) {
          
        //Create an object for the scanner class
        Scanner input = new Scanner(System.in);
       
        //creat an object to allow input vaidation 
        Login login = new Login();
        
        // create an object for the scanner class
        Message message = new Message();
        
        fourth_main_menu menu = new fourth_main_menu();
        menu.displayMenu();
        
        
        //Declaring variables
        String firstname;
        String lastname;
        String username;
        String password;
        String cellphonenumber;
        
        //Declaring variables
        String messageID = null;
        String recipientCell;
        String messageText;
        int messageNumber;
        String storedMessages;
        int totalMessages;
        String disregardmessages;
        
        //Output
        System.out.println("Enter firstname.");
        firstname = input.nextLine();
        
        System.out.println("Enter your lastname.");
        lastname = input.nextLine();
        
        System.out.println("Enter your username.");
        username = input.nextLine();
        
        //validate
        if(login.checkusername(username)){
            System.out.println("Username successfully captured.");
        }else{
            System.out.println("Username is not correctly formatted;please ensure that ypur username contains an underscore and no more than five characters in length.");
        }
          
        System.out.println("Enter your password.");
        password = input.nextLine();
        
        //validate
        if(login.checkpassword(password)){
            System.out.println("password successfully captured");
        }else{
            System.out.println("Pssword is not correctly formatted;please ensure that the password contains at least eight characters,a capital letter,a number,,and aspecial character");
        }
        
        System.out.println("Enter your cellphonenumber.");
        cellphonenumber = input.nextLine();
        
        //validate
        if(login.checkcellphonenumber(cellphonenumber)){
            System.out.println("cellphonenumber successfully added.");
        }else{
            System.out.println("cellphonenumber incorrectly formatted or does not contain international code.");
        }
        
        
        
        //PART 2
        
       System.out.println("""
        Welcome to QuickChat
        -------------------
        1. Send Messages
        2. Show recently sent messages
        3. Quit
        4. Display Sent Messages Report
        """);
       
       
    }   
}



  
       
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
   