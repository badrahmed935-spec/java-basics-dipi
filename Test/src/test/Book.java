/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

/**
 *
 * @author USER
 */
public class Book extends LibraryItem {
    private String author;
    private int numberOfPages;

    public Book() {
    }

    public Book( String title, int yearOFPublication,String author, int numberOfPages) {
        super(title, yearOFPublication);
        this.author = author;
        this.numberOfPages = numberOfPages;
    }

    public Book(String author, int numberOfPages) {
        this.author = author;
        this.numberOfPages = numberOfPages;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
    @Override
    public void disPlay(){
        System.out.println("author :"+author);
        System.out.println("Number of pages :"+numberOfPages);
        System.out.println("Title :"+title);
        System.out.println("year of publication :"+yearOFPublication);
    }
}
