/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package question4;

/**
 *
 * @author USER
 */
public class Bicycle implements Drivable{

    public Bicycle() {
    }
    
    @Override
    public void start(){
        System.out.println("the bicycle started.");
    }
    @Override
    public void stop(){
        System.out.println("the bicycle stoped .");
    }
    @Override
    public String turn(String direction){
       return direction; 
    }
}
