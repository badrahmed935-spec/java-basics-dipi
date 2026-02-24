/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package employee;

/**
 *
 * @author USER
 */
public class Employee {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        employeeoop r1=new employeeoop(152,"bassem",false);
        r1.print_Emp_Data();
        employeeoop e1=new employeeoop(158,"ahmed","oop",1578.2,17852.5,true);
        e1.print_Emp_Data();
        System.out.println("Before set salary");
        e1.setsalary(100000,20000);
        e1.print_Emp_Data();
    }
    
}
