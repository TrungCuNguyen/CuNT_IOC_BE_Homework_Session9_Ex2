package org.example;

public class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void printInfo () {
        System.out.printf("Title: %s\n", title);
        System.out.printf("Author: %s\n", author);
        System.out.printf("Price: %s\n", price);
    }

    public static void main(String[] args) {
        Book book1 = new Book("Harry Potter", "JK.Rowling", 100_000);
        Book book2 = new Book("Harry Potter 2", "JK.Rowling", 400_000);
        Book book3 = new Book("Harry Potter 3", "JK.Rowling", 300_000);

        Book[] arrBook = new Book[3];
        arrBook[0] = book1;
        arrBook[1] = book2;
        arrBook[2] = book3;

        System.out.println("------List of books----------");
        for (int i = 0; i < arrBook.length; i++) {
            arrBook[i].printInfo();
            System.out.println();
        }
    }
}