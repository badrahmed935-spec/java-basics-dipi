/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qusetion2;

import java.util.ArrayList;

public class LIbrary {
    ArrayList<Book> collection;
    public LIbrary(){
        collection = new ArrayList();
    }
    public void addBook(Book b){
        collection.add(b);
    }
    public Book findBook(String title){
        for(Book b : collection){
            if (b.getTitle().equalsIgnoreCase(title)){
                return b;
            }
        }
        return null;
    }
}
