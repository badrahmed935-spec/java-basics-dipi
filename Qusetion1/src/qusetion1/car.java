/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qusetion1;

/**
 *
 * @author USER
 */
public class car {
    private String make;
    private String modal;
    private int year;
    private double speed;

    public car() {
    }

    public car(String make, String modal, int year, double speed) {
        this.make = make;
        this.modal = modal;
        this.year = year;
        this.speed = speed;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModal() {
        return modal;
    }

    public void setModal(String modal) {
        this.modal = modal;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
    
    public void startEngine (){
        System.out.println("the engine has started.");
    }
    public double accelerate (double increment){      
        System.out.println("accelerate ="+(speed+increment));
        return speed =speed +increment;
    }
    public double getspeed(){
        return speed;
    }

    @Override
    public String toString() {
        return "car{" + "make=" + make + ", modal=" + modal + ", year=" + year + ", speed=" + speed + '}';
    }
    
}
