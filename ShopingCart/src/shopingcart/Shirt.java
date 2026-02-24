/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shopingcart;

/**
 *
 * @author USER
 */
public class Shirt extends Item {
    private char fat;

    public Shirt(char f) {
        fat=f;
    }

    public Shirt(String description, char colorCode, double price,char f) {
        super(description, colorCode, price);
        fat=f;
    }
    @Override
      public void display(){
      System.out.println("description :"+description+"      "+"colorCode :"+colorCode+"     "+"price:"+price);
        System.out.println("fat  :"+fat);
  }
}
