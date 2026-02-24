/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

/**
 *
 * @author USER
 */
public class LibraryItem {
    protected String title;
    protected int yearOFPublication;

    public LibraryItem() {
    }

    public LibraryItem(String title, int yearOFPublication) {
        this.title = title;
        this.yearOFPublication = yearOFPublication;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYearOFPublication() {
        return yearOFPublication;
    }

    public void setYearOFPublication(int yearOFPublication) {
        this.yearOFPublication = yearOFPublication;
    }
    public void disPlay(){
        System.out.println("title :"+title);
        System.out.println("year of publication :"+yearOFPublication);
    }
}
