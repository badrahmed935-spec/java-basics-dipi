/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

/**
 *
 * @author USER
 */
public class Course {
    private String CourseTitle;
    private String CourseCode;
    private Professor PrimaryINstructor;
    private Student[] student;
    public Course(){     
    }

    public Course(String CourseTitle, String CourseCode, Professor PrimaryINstructor, Student[] student) {
        this.CourseTitle = CourseTitle;
        this.CourseCode = CourseCode;
        this.PrimaryINstructor = PrimaryINstructor;
        this.student = student;
    }

    public String getCourseTitle() {
        return CourseTitle;
    }

    public void setCourseTitle(String CourseTitle) {
        this.CourseTitle = CourseTitle;
    }

    public String getCourseCode() {
        return CourseCode;
    }

    public void setCourseCode(String CourseCode) {
        this.CourseCode = CourseCode;
    }

    public Professor getPrimaryINstructor() {
        return PrimaryINstructor;
    }

    public void setPrimaryINstructor(Professor PrimaryINstructor) {
        this.PrimaryINstructor = PrimaryINstructor;
    }

    public Student[] getStudent() {
        return student;
    }

    public void setStudent(Student[] student) {
        this.student = student;
    }
    
    
}
