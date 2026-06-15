/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chat_app;

import static java.lang.Double.max;
 import java.util.Scanner;
/**
 *
 * @author Student
 */
public class fourth_main_menu {
   

public class FourthMenu {

    private Message message;

    public FourthMenu(Message message) {
        this.message = message;
    }
     Scanner input = new Scanner(System.in);

    Message message = new Message();


    public void displayMenu() {

        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== QUICKCHAT MENU =====");
            System.out.println("1. Send Message");
            System.out.println("2. Show Sent Messages");
            System.out.println("3. Show Total Messages");
            System.out.println("4. Quit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Message ID: ");
                    String messageID = input.nextLine();

                    if (!message.checkMessageID(messageID)) {
                        System.out.println("Message ID exceeds 10 characters.");
                        break;
                    }

                    System.out.print("Enter Recipient Number: ");
                    String recipient = input.nextLine();

                    String recipientResult =
                            message.checkRecipientCell(recipient);

                    if (!recipientResult.equals("Cell phone number successfully captured")) {
                        System.out.println(recipientResult);
                        break;
                    }

                    System.out.print("Enter Message: ");
                    String messageText = input.nextLine();

                    String hash =
                            message.createMessageHash(messageID, messageText);

                    System.out.println("Message Hash: " + hash);

                    System.out.println(message.sentMessage(messageText));

                    break;

                case 2:

                    System.out.println(message.printMessages());

                    break;

                case 3:

                    System.out.println("Total Messages Sent: "
                            + message.returnTotalMessages());

                    break;

                case 4:

                    System.out.println("Goodbye!");

                    break;

                default:

                    System.out.println("Invalid option.");
            }

        } while (choice != 4);
    }
    
    int max = 100;
    int totalmessage = 0;
    int disregardcounter = 0;
    int messageTextcounter = 0;
    
    String [] messageid=new String[max];
    String [] messageHash=new String[max];
    String [] storedmessages=new String[max];
    String [] messageText=new String[max];
    String [] recipientCall=new String[max];
    String [] disregardmessage=new String[max];
    
    
    public void disregardmessage(){
        System.out.println("Enter message to diregard");
        String message.input.nextLine();
        disregardmessage[disregardcounter++]=message;
        System.out.print("message disregarded");
    }
    
    public void  storedmessagename(){
        int option; 
        
        do {
            System.out.println("\n===============STORED MESSAGE==================");
            System.out.println("1.Display sender and recipient"); 
            System.out.println("2, Display Longest Message");
            System.out.println("3. Searchby messageid");
            System.out.println("4. Search by recipient");
            System.out.println("5. Delete message by hash ");
            System.out.println("6. Display full report");
            option = input.nextInt();
            input.nextLine();
            switch(option){
                    case 1:
                        Displaysenderandrecipient();
                        break;
                    case 2:
                        DisplayLongestMessage();
                        break;
                    case 3:
                        System.out.println("Enter the message id");
                        
                        Searchbymessageid(input.nextLine());
                        break;
                    case 4: 
                        System.out.println("Enter message recipient ");
                        
                        Searchbyrecipient(input.nextLine());
                        break;
                    case 5: 
                         System.out.println("Enter message Hash");
                         
                        Deletemessagebyhash(input.nextLine());
                    case 6: 
                        Displayfullreport();
                    default :
                        System.out.println("selected invalid input");
            }
        }while(option != 5);
    }
            
        
      
    public void  displaysenderandrecipient(){
        if (messageTextcounter ==0){
            System.out.println("no stored message");
        
    }
    for(int i=0;i<messageTextcounter;i++){
    System.out.println(" recipientcall"+ recipientCall[i]);
    
    }
    }
    
  public void  displayLongestmessage() {
      if(messageTextcounter ==0 ){
          System.out.println(" no stored message");
          
      }
      int longest=0;
      for (int i=1; i<messageTextcounter;i++){
          if (storedmessages[i].length()> storedmessages(longest).length()){
              longest=i;
                 
          }
      }
      System.out.println( "\nLongest Message ");
      System.out.println("id "+ messageid[longest] );
      System.out.println("recipientcall"+ recipientCall[longest] );
      System.out.println(" messageText" +messageText[longest] ); 
  }  
    
    public void Searchbymessageid(String id){
      for (int i=0;i<messageTextcounter;i++) {
          
          if(messageid[i].equalsIgnoreCase(id)){
               System.out.println("recipientcall"+ recipientCall[i] ); 
               System.out.println(" messageText" +messageText[i] ); 
          }
      } 
    }
   
    public void Searchbyrecipient(String recipient){
      boolean found=false;
      for (int i=0;i<messageTextcounter;i++){
          if( recipient[i].equalsIgnoreCase(recipient))
           System.out.println("\nid "+ messageid[i] );
      System.out.println("recipientcall"+ recipientCall[i] );
      System.out.println(" messageText" +storedmessages[i] ); 
      found=true;
      }
       if (!found){
           System.out.println("no message found");
       }
    }
    
    public void Deletemessagebyhash(String hash){
        for(int i=0;i<messageTextcounter;i++){
            if(messageHash[i].equalsIgnoreCase(hash)){
                for(int j=i;j<messageTextcounter;j++){
                  messageid[j]=messageid[j+1];
                  messageHash[j]= messageHash[j+1];
                  recipientCall[j]=recipientCall[j+1];
                  storedmessages[j]=storedmessages[j+1];
                }
               messageTextcounter--; 
               System.out.println("message deleted successfully");
            }
        }
    }
    
    public void Displayfullreport(){
        System.out.println("\n=============FULL REPORT===========");
        for (int i=0;i<messageTextcounter;i++){
            System.out.println("\nmessage "+ (i+1));
            System.out.println("\nid "+ messageid[i] );
            System.out.println("\nmessageHash "+ messageHash[i] );
      System.out.println("recipientcall"+ recipientCall[i] );
      System.out.println(" messageText" +storedmessages[i] ); 
      System.out.println("\n=============END OF REPORT===========");
     
            
        }
          
    }
}
}   

    
