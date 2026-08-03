package com.irede.capacita.java.models;

public class Book {
    private String title;
    private String author;
    private Boolean isAvaliable;

    public Book(String title, String author){
        this.title = title;
        this.author = author;
        this.isAvaliable = true;
    }

    @Override
    public String toString() {
        return "Book [title=" + title + ", author=" + author + "]";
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
}
