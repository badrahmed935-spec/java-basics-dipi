/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

/**
 *
 * @author USER
 */
public class student_data {
    private String name;
    private double grate;
    private String appreciation;
    

    public student_data(String name, double grate, String appreciation) {
        this.name = name;
        this.grate = grate;
        this.appreciation = appreciation;
    }

    public student_data(String name, double grate) {
        this.name = name;
        this.grate = grate;
    }

    public student_data() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGrate() {
        return grate;
    }

    public void setGrate(double grate) {
        this.grate = grate;
    }

    public void getappreciation() {
       if(grate>=85){
            System.out.println("Congratlation bro your appreciation is Excellent");}
       else if(grate>=75){
        System.out.println("keep going bro your appreciation is Very good");
    }else if(grate>=65){
           System.out.println("the next year is better your appreciation is Good");
    }else if (grate>=50){
           System.out.println("you must more practise bro your appreciation is Scussful");
    }else{
            System.out.println("your are a stubed man your appreciation is Falid");
    } 
    }
    }


