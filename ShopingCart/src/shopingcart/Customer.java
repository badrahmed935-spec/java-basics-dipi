/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shopingcart;

/**
 *
 * @author USER
 */
public class Customer {
    private String name;
    private int ID;
    private int ssn;

    public Customer() {
    }

    public Customer(String name) {
        this.name = name;
    }
    public Customer(String name,int ID){
        this(name);
        this.ID=ID;
    }

    public Customer(String name, int ID, int ssn) {
        this.name = name;
        this.ID = ID;
        this.ssn = ssn;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public int getID() {
        return ID;
    }
    private void setssn(){
        
    }
        private int getssn(){
        return ssn;
    }
        public void display(){
            System.out.println("name"+name+"ID"+ID+"ssn"+ssn);
        }
    
}
