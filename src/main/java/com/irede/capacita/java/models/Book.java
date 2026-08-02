package com.irede.capacita.java.models;

public class Book {
    private String title;
    private String author;
    private Boolean isAvaliable;
    private int stock;

    public Book(String title, String author, Boolean isAvaliable, int stock){
        this.title = title;
        this.author = author;
        this.isAvaliable = isAvaliable;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Book [title=" + title + ", author=" + author + ", isAvaliable=" + isAvaliable + ", stock=" + stock
                + "]";
    }



    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Boolean getIsAvaliable() {
        return isAvaliable;
    }

    public void setIsAvaliable(Boolean isAvaliable) {
        this.isAvaliable = isAvaliable;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
