/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaproject;

public class Admin extends User{
    int empid;
    
    boolean registration(int empid,char[] password){
        if(empid<1000||empid>9999||! passwordCheck(password))
            return false;
        this.empid=empid;
        return true;
    }
}
