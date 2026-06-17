package com.data;

public class User {
    private String name;
    private String isbn;
    private  int aisle;
    private String author;
    private String ID;

    public User(){

    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public User(String name, String isbn, int aisle, String author) {
        this.name = name;
        this.isbn = isbn;
        this.aisle = aisle;
        this.author = author;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getAisle() {
        return aisle;
    }

    public void setAisle(int aisle) {
        this.aisle = aisle;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }


    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", isbn='" + isbn + '\'' +
                ", aisle='" + aisle + '\'' +
                ", author='" + author + '\'' +
                ", ID='" + ID + '\'' +
                '}';
    }
}
