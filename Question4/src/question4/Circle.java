/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package question4;

/**
 *
 * @author USER
 */
public class Circle extends Shape {
    private double R;
    public Circle(){}
    public Circle(double R) {
        this.R = R;
    }

    public double getR() {
        return R;
    }

    public void setR(double R) {
        this.R = R;
    }
    
    @Override
    public double getArea(){
        return 3.14*(R*R);
    } 
  
    
}
