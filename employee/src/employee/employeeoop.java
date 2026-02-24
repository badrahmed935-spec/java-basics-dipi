/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employee;

/**
 *
 * @author USER
 */
public class employeeoop {
    private int Emp_ID; 
    private String Name;
    private String Depart;
    private Double salary;
    private Double Bonus;
    private Boolean Resident; 
    public employeeoop(){
        Emp_ID=306030;
        Name="Badr";
        Depart="engineer";
        salary=30000.0;
        Bonus=10000.0;
        Resident=true;
    }
        public employeeoop(int q,String c){
        Emp_ID=q;
        Name=c;
        Depart="engineer";
        salary=30000.0;
        Bonus=10000.0;
        Resident=true;
    }
        public employeeoop(int r,String g,boolean m){
        Emp_ID=r;
        Name=g;
        Depart="engineer";
        salary=30000.0;
        Bonus=10000.0;
        Resident=m;
    }
             public employeeoop(int r,String g,String f,double v,double o,boolean m){
        Emp_ID=r;
        Name=g;
        Depart=f;
        salary=v;
        Bonus=o;
        Resident=m;
    }
    public void setsalary(double S){
        salary=S;
    }
    public void setsalary(double a,double b){
        salary =a; 
        Bonus=b;
    }
    public void setDepart(String D){
        Depart=D;
    }
    public void setEmpID(int x){
        Emp_ID=x;
    }
    public void print_Emp_Data(){
        System.out.println("Emp_ID="+Emp_ID);
        System.out.println("Name="+Name);
        System.out.println("Depart="+Depart);
        System.out.println("salary="+salary);
        System.out.println("Bonus="+Bonus);
        System.out.println("Resident="+Resident);
        
}
}
