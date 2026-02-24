/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myfirstoopproject;

/**
 *
 * @author USER
 */
  enum Gender{male,female};
   enum course{English,Arabic,math,progrem,circuits,electroncs};
   enum semester{winter,summer,pring,fall};
public class RegisterForm {
   String stdName;  
   Gender stdGender;
   course stdcourse;
   semester stdSemester;
   public RegisterForm(){
       stdName="no name";
       stdGender=Gender.male;
       stdcourse=course.electroncs;
       stdSemester=semester.winter;
               
   }
}
 
