/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package question4;

/**
 *
 * @author USER
 */
public abstract class Shape  {
    protected String color;
  public  abstract double getArea();

    public void setColor(String color) {
        this.color = color;
    }
    
    public String getColor() {
        return color;
    }
     
}
