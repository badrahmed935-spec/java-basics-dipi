/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

/**
 *
 * @author USER
 */
public class Student extends Person{
    private String major;
    private String department;

    public Student() {
    }

    public Student(String major, String department) {
        this.major = major;
        this.department = department;
    }
        public Student(String name,int id,String major, String department) {
       this.name=name;
       this.id=id;
            this.major = major;
        this.department = department;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    @Override
    public void displayDetails(){
             System.out.println("name :"+name);
        System.out.println("ID :"+id);
        System.out.println("major :"+major);
        System.out.println("department :"+department);
    }
            
    
    
}
