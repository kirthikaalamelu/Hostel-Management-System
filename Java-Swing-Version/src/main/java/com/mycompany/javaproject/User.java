/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaproject;


public class User {
        char[] password;
        String name;
        int questionindex;
        String answer;
        
        boolean passwordCheck(char[] pwd){
           int uppercase=0;
           int lowercase=0;
           int digit=0;
           int specialcharacter=0;
           int len=pwd.length;
           for(char c:pwd){
                if (Character.isUpperCase(c)) 
                    uppercase = 1;
                else if (Character.isLowerCase(c)) 
                    lowercase = 1;
                else if (Character.isDigit(c)) 
                    digit = 1;
                else 
                    specialcharacter = 1;            
           }
           if(uppercase==1 && lowercase==1 && digit==1 && len>=8 && specialcharacter==1){
              password=pwd;
              return true;
           }
           return false;
        }
}
