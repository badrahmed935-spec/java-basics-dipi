/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

/**
 *
 * @author USER
 */
public class Videotape extends LibraryItem {
    private String author;
    private double runTimeMinutes;

    public Videotape() {
    }

    public Videotape(String title, int yearOFPublication,String author, double runTimeMinutes) {
        super(title, yearOFPublication);
        this.author = author;
        this.runTimeMinutes = runTimeMinutes;
    }

    public Videotape(String author, double runTimeMinutes) {
        this.author = author;
        this.runTimeMinutes = runTimeMinutes;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getRunTimeMinutes() {
        return runTimeMinutes;
    }

    public void setRunTimeMinutes(double runTimeMinutes) {
        this.runTimeMinutes = runTimeMinutes;
    }
        @Override
    public void disPlay(){
        System.out.println("author :"+author);
        System.out.println("Run time minutes :"+runTimeMinutes);
        System.out.println("Title :"+title);
        System.out.println("year of publication :"+yearOFPublication);
    }
    
}
