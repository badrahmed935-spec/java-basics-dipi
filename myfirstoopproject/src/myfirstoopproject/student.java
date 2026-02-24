/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myfirstoopproject;

/**
 *
 * @author USER
 */
public class student extends person{
    int study_level;
    String specializatoin;
    double GPA;

    public student() {
    }
    public student(String n,Double a,String ad,String na,int s,String sp,double G){
          name=n;
        age=a;
        address=ad;
        nationality=na;
        study_level=s;
        specializatoin=sp;
        GPA=G;
        
}

    public void setGPA(double GPa) {
        GPA = GPa;
    }

    public double getGPA() {
        return GPA;
    }

    public void setSpecializatoin(String specializatoin) {
        this.specializatoin = specializatoin;
    }

    public String getSpecializatoin() {
        return specializatoin;
    }

    public void setStudy_level(int study_level) {
        this.study_level = study_level;
    }

    public int getStudy_level() {
        return study_level;
    }
    
    
}
