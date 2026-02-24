/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qusetion1;

/**
 *
 * @author USER
 */
public class Student {
    private String name ;
    private int id ;
    private double gpa ;
    public Student(){     
    }
    public Student(String name) {
       this.name=name;
    }
    public Student (String name,int id ,double gpa ){
        this.name=name;
        this.id=id ;
        this.gpa=gpa;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public double updateGPA(double newGrate){
        System.out.println("the new GPA ="+(gpa+newGrate)/2);
        return gpa=(gpa+newGrate)/2;
    }
    public void displayInfo(){
        System.out.println("Student ["+"name ="+name+",  ID ="+id+",  GPA ="+gpa+"] .");
    }
    
}
