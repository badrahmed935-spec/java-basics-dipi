/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication9;

/**
 *
 * @author USER
 */
public class ShoopingCart {
    public static void main (String args[]){
        Item item1=new Item();
        Item item2=new Item();
        item1.id=124;
        item2.price=10.5;
        item1.descr="shirt";
        item2.quntity=9;
        System.out.println(" id for item1  "+  item1.id);
        System.out.println("price for item2"+ item2.price);
    }
}
