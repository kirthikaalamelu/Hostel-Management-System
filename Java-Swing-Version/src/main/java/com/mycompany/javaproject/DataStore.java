/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaproject;
import java.io.*;
import java.util.ArrayList;


public class DataStore {
    
    static final int max_users=200;
    
    static ArrayList<Student> loadStudentsLogin(){
        File load=getDataFile("Studentlogin.txt");
        ArrayList<Student> stulogin=new ArrayList<>();
        try{
            BufferedReader br=new BufferedReader(new FileReader(load));
            String line;
            while((line=br.readLine())!=null){
                if(!line.trim().isEmpty()){
                    Student s=new Student();
                    s.regno=Integer.parseInt(line.substring(0,20).trim());
                    s.password=line.substring(20, 40).trim().toCharArray();
                    s.questionindex=Integer.parseInt(line.substring(40,60).trim());
                    s.answer=line.substring(60,110).trim();
                    stulogin.add(s);
                }           
            }
            br.close();
        }catch(IOException e){
            System.out.println("Error Reading Student Login file");
        }
        return stulogin;
    }
    
    static void saveStudentsLogin(ArrayList<Student> stulogin){
        File save=getDataFile("Studentlogin.txt");
        try{
            BufferedWriter bw=new BufferedWriter(new FileWriter(save));
            for(Student s: stulogin){
                String reg=String.format("%-20d", s.regno);
                String pwd=String.format("%-20s",new String(s.password));
                String questionindex=String.format("%-20d",s.questionindex);
                String answer=String.format("%-50s",s.answer);
                bw.write(reg+pwd+questionindex+answer+"\n");
            }
            bw.close();
        }catch(IOException e){
            System.out.println("Error writing in Student login file");
        }
    }
    
    static ArrayList<Admin> loadAdmins(){
        File load=getDataFile("Admindetails.txt");
        ArrayList<Admin> admindata=new ArrayList<>();
        try{
            BufferedReader br=new BufferedReader(new FileReader(load));
            String line;
            while((line=br.readLine())!=null){
                if(!line.trim().isEmpty()){
                    Admin a=new Admin();
                    a.empid=Integer.parseInt(line.substring(0,20).trim());
                    a.password=line.substring(20, 40).trim().toCharArray();
                    a.questionindex=Integer.parseInt(line.substring(40,60).trim());
                    a.answer=line.substring(60,110).trim();
                    admindata.add(a);
                }           
            }
            br.close();
        }catch(IOException e){
            System.out.println("Error Reading Admin Details file");
        }
        return admindata;
    }
    
    static void saveAdmins(ArrayList<Admin> admindata){
        File save=getDataFile("Admindetails.txt");
        try{
            BufferedWriter bw=new BufferedWriter(new FileWriter(save));
            for(Admin a: admindata){
                String eid=String.format("%-20d", a.empid);
                String pwd=String.format("%-20s",new String(a.password));
                String questionindex=String.format("%-20d",a.questionindex);
                String answer=String.format("%-50s",a.answer);
                bw.write(eid+pwd+questionindex+answer+"\n");
            }
            bw.close();
        }catch(IOException e){
            System.out.println("Error writing in admin details file");
        }
    }
    
    static ArrayList<Student> loadStudents(){
        File load=getDataFile("Studentdetails.txt");
        ArrayList<Student> studata=new ArrayList<>();
        try{
            BufferedReader br=new BufferedReader(new FileReader(load));
            String line;
            while((line=br.readLine())!=null){
                if(!line.trim().isEmpty()){
                    Student s=new Student();
                    s.regno=Integer.parseInt(line.substring(0,20).trim());
                    s.name=line.substring(20, 70).trim();
                    s.course=line.substring(70,120).trim();
                    s.roomno=Integer.parseInt(line.substring(120,140).trim());
                    studata.add(s);
                }           
            }
            br.close();
        }catch(IOException e){
            System.out.println("Error Reading Student details file");
        }
        return studata;
    }
    
    static void saveStudents(ArrayList<Student> studata){
        File save=getDataFile("Studentdetails.txt");
        try{
            BufferedWriter bw=new BufferedWriter(new FileWriter(save));
            for(Student s: studata){
                String reg=String.format("%-20d", s.regno);
                String roomno=String.format("%-20d", s.roomno);
                bw.write(reg+String.format("%-50s", s.name)+String.format("%-50s",s.course)+roomno+"\n");
            }
            bw.close();
        }catch(IOException e){
            System.out.println("Error writing in Student details file");
        }
    }
    
    static ArrayList<Student> loadVacatedStudents(){
        File load=getDataFile("VacatedStudentdetails.txt");
        ArrayList<Student> vacated=new ArrayList<>();
        try{
            BufferedReader br=new BufferedReader(new FileReader(load));
            String line;
            while((line=br.readLine())!=null){
                if(!line.trim().isEmpty()){
                    Student s=new Student();
                    s.regno=Integer.parseInt(line.substring(0,20).trim());
                    s.name=line.substring(20, 70).trim();
                    s.course=line.substring(70,120).trim();
                    s.roomno=Integer.parseInt(line.substring(120,140).trim());
                    vacated.add(s);
                }           
            }
            br.close();
        }catch(IOException e){
            System.out.println("Error Reading Student details file");
        }
        return vacated;
    }
    
    static void saveVacatedStudents(ArrayList<Student> vacated){
        File save=getDataFile("VacatedStudentdetails.txt");
        try{
            BufferedWriter bw=new BufferedWriter(new FileWriter(save));
            for(Student s: vacated){
                String reg=String.format("%-20d", s.regno);
                String roomno=String.format("%-20d", s.roomno);
                bw.write(reg+String.format("%-50s", s.name)+String.format("%-50s",s.course)+roomno+"\n");
            }
            bw.close();
        }catch(IOException e){
            System.out.println("Error writing in Student details file");
        }
    }
    
   private static File getDataFile(String fileName) {
    File dataFolder = new File(
        System.getProperty("user.home"),
        "HostelManagementSystem/data"
    );

    if (!dataFolder.exists()) {
        dataFolder.mkdirs();
    }

    return new File(dataFolder, fileName);
   }
}
