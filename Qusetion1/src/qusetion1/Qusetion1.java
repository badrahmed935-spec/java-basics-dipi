/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package qusetion1;

/**
 *
 * @author USER
 */
public class Qusetion1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        car c1 =new car("hondai","alentra",2025,66.5);
        System.out.println(c1.toString());
        System.out.println(c1.getMake());
        c1.accelerate(40);
        System.out.println("speed after increment = "+c1.getspeed());
        c1.startEngine();
        car c2 =new car ();
        c2.setMake("porch");
        c2.setModal("911");
        c2.setSpeed(80.6);
        c2.setYear(2023);
        System.out.println(c2.toString());
        c2.startEngine();
        c2.accelerate(35);
        c2.accelerate(40.0);
        System.out.println("current speed"+"="+c2.getspeed());
          Student s1=new Student("badr",401021,3.5);
          s1.displayInfo();
          s1.updateGPA(3.8);
          System.out.println("the new GPA ="+s1.getGpa());
          s1.displayInfo();
          s1.updateGPA(3.9);
          s1.displayInfo();
          
    }
    
}
