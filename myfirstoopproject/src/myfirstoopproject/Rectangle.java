/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myfirstoopproject;

/**
 *
 * @author USER
 */
public class Rectangle {
    private double length;  
    private double width;
    public Rectangle (){
        length=15;
        width=10;
        System.out.println("welcome to our Hotal");
        System.out.println("badr");
    }
    public void setlength(double l){
        length=l;
    }
        public void setwidth(double w){
        width=w;
    }
        public double getlength(){
            return length;
        }
        public double getwidth(){
            return width;
        }
        public double getarea(){
            return length*width;
        }
}
