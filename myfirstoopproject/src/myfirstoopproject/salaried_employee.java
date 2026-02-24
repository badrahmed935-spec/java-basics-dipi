/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myfirstoopproject;

/**
 *
 * @author USER
 */
public class salaried_employee extends person{
    double bouns;
    double deduction;
    int salary;
    public salaried_employee(){
         
    }
    public salaried_employee(String n,Double a,String ad,String na,double b,double d){
                name=n;
        age=a;
        address=ad;
        nationality=na;
        bouns=b;
        deduction=d;
    }
    public double getsalary(){
       return salary +bouns-deduction;
    }
}
