/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qusetion2;

/**
 *
 * @author USER
 */
public class Vehicle {
    Engine engine;
    public Vehicle(int h){
        engine=new Engine(h);
    }
    public void start(){
        engine.startEngine();
    }
    
    
}
