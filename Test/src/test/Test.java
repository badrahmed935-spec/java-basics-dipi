/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package test;

import java.util.Scanner;

public class Test {
public static void course(Course c) {

    System.out.println("Instructor:");
    c.getPrimaryINstructor().displayDetails();

    System.out.println("Students:");
    for (Student s : c.getStudent()) {
        s.displayDetails();
    }
}


    public static void main(String[] args) {

        Person s1=new Student("Badr",401021,"Engineering","Systems and Computers");
        Person p1=new Professor("Ahmed",123,"Engineering","Systems and Computers");
        Person [] array=new Person[2];
        array[0]=s1;
        array[1]=p1;
        for(Person p:array){
            p.displayDetails();
       }
        Professor p2=new Professor("fared",321,"Engineering","Computers");
        Professor p3=new Professor("fawzy",563,"Engineering","Computers");

        Student [] student=new Student[3];

        Student s2=new Student("Badr",401021,"Engineering","Systems and Computers");
         Student s3=new Student("Mohamed",401025,"Engineering","Systems and Computers");
        student[0]=s2;
        student[1]=s3;
        student[2]=(Student)s1;
        Course []arr=new Course[3];
        Course c1=new Course("programming","sc123",(Professor)p1,student);
        Course c2=new Course("Mathmatics","sc135",p2,student);
        Course c3=new Course("circiuts","sc103",p3,student);
        arr[0]=c1;
        arr[1]=c2;
        arr[2]=c3;

        course(c1);
        course(c2);
        course(c3);









//        LibraryItem b1=new Book("java",2019,"badr",1225);
//        b1.disPlay();
//          LibraryItem b2=new Videotape("java",2023,"adel nesem",120);
//        b2.disPlay();





//       Scanner sc=new Scanner(System.in);
//       student_data s1=new student_data();
//        System.out.println("Enter your name :");
//        String name=sc.next();
//        System.out.println("Enter your grade bro");
//        double grate=sc.nextDouble();
//        s1.setName(name);
//        s1.setGrate(grate);
//        s1.getappreciation();
//        System.out.println("Enter your name :");
//        String name2=sc.next();
//        System.out.println("Enter your grade bro");
//        double grate2=sc.nextDouble();
//        student_data s2=new student_data(name2,grate2);
//        System.out.println("name :"+s2.getName());
//        System.out.println("grate :"+s2.getGrate());
//        s2.getappreciation();
//        student_data s3=new student_data();
//        System.out.println("Enter your name :");
//        String name3=sc.next();
//        System.out.println("Enter your grade bro");
//        double grate3=sc.nextDouble();
//        s3.setName(name3);
//        s3.setGrate(grate3);
//        s3.getappreciation();
//        student_data s4=new student_data();
//        System.out.println("Enter your name :");
//        String name4=sc.next();
//        System.out.println("Enter your grade bro");
//        double grate4=sc.nextDouble();
//        s4.setName(name4);
//        s4.setGrate(grate4);
//        s4.getappreciation();
//        student_data s5=new student_data();
//        System.out.println("Enter your name :");
//        String name5=sc.next();
//        System.out.println("Enter your grade bro");
//        double grate5=sc.nextDouble();
//        s5.setName(name5);
//        s5.setGrate(grate5);
//        s5.getappreciation();
}
}