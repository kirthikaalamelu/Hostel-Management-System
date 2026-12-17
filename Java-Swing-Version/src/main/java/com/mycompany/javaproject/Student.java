/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaproject;

public class Student extends User {
    int regno;
    String course;
    int roomno=0;
   
    boolean registration(int regno,char[] password){
        if(regno<1000||regno>9999|| !passwordCheck(password))  //regno should be 4-digit and password should satisfy the criteria
            return false;
        this.regno=regno;
        return true;
    }
    
    void collectData(String name, int regno, String course) {
        this.name = name;
        this.regno = regno;
        this.course = course;
    }
    
}
