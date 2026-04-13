/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chat_app;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Student
 */
class Login {

    private String storedUsername;
    private String storedPassword;
    private String storedCellphonenumber;
    private String firstname;
    private String lastname;
    
    
    //method to validate the username
    boolean checkusername(String username){
        return username.contains("_") && username.length() <=5;
    }
    
    //method to validate the cellphonenumber
    boolean checkcellphonenumber(String cellphonenumber){
        
        //declaring a variable to store the pattern
        String regex = "^(\\+27|0)[6-8][0-9]{8}$";
        
        //pattern object to compile the regex pattern
        Pattern pattern = Pattern.compile(regex);
        
        //matcher object to compare the cellphonenumber to the pattern
        Matcher matcher = pattern.matcher(cellphonenumber);
        
        //return true if cellphonenumber matches the pattern
        return matcher.matches(); 
    }
    
    //method to validate password
    boolean checkpassword(String password){
         
        //declare a variable to store the pattern
        String regex = "^(?=.*[@#$%^&])(?=.*[A-Z])(?=.*[0-9]).{8,}$";
        
        //pattern object to compile regex pattern
       Pattern pattern = Pattern.compile(regex);
        
        //match object to compare the password to the patrern
        Matcher matcher = pattern.matcher(password);
        
        //return true if password matches the pattern
        return matcher.matches();
    }
    //validate username,password,and cellphonenumber. returns errormessages or success.
     public String registeruser(String firstname, String lastname, String username, String password, String cellphonenumber){
         if(!checkusername(username)){
             return "Username is not correctly formatted;please ensure that ypur username contains an underscore and no more than five characters in length.";
         }else if (checkpassword(password)){
             return "Pssword is not correctly formatted;please ensure that the password contains at least eight characters,a capital letter,a number,,and aspecial character.";
         }else if (checkcellphonenumber(cellphonenumber)){
             return "cellphonenumber incorrectly formatted or does not contain international code.";
         }else{
             this.storedUsername = username;
             this.storedPassword = password;
             this.storedCellphonenumber = cellphonenumber;
             this.firstname = firstname;
             this.lastname =lastname;
             return "User has been registered successfully";
         }
    

     }
    //validate all user details and returns specific message
    public boolean loginuser(String username, String password){
        return username.equals(storedUsername) && password.equals(storedPassword);
    }    
    //return login status 
    public String returnloginstatus(String username, String password){
        if(loginuser(username, password)){
            return "Welcome" + firstname + "," + lastname +"It is great to see you again";
        }else{
            return "Username or password incorrect, please try again";
        }
    }
}
