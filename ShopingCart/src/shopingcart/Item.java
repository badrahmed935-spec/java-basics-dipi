/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shopingcart;

/**
 *
 * @author USER
 */
class Item {
    
  public String description;
  public char colorCode;
  public double price;

    public Item() {
    }

    public Item(String description, char colorCode, double price) {
        this.description = description;
        this.colorCode = colorCode;
        this.price = price;
    }

  public void display(){
      System.out.println("description :"+description+"   "+"colorCode  :"+colorCode+"   "+"price  :"+price);
  }
}
