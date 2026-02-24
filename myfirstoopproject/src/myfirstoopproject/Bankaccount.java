/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myfirstoopproject;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class Bankaccount {
   static Scanner in =new Scanner(System.in);
    private double Balance;
    private String accName;
    private int accNumber;
    public Bankaccount(){
    Balance=0.0;
}
    public Bankaccount(String i,int j){
        
    }
    public void CreateNewAccountI(){
        System.out.println("Enter your name:");
        String i=in.nextLine();
        System.out.println("Enter your ID");
        int j=in.nextInt();
        System.out.println("your balance =0.0");
        System.out.println("Welcome to our Bank ");
}
    public void Withdrawalprocess(){
        System.out.println("Enter your balance you want to deposte");
        double x=in.nextDouble();
        Balance+=Balance;
        System.out.println("your balance="+Balance);
}
    public void Depositprocess(){
        System.out.println("Enter your Balance you want it");
        double y=in.nextDouble();
        Balance-=Balance;
        System.out.println("your balance="+Balance);
    }
    
}