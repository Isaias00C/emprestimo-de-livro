package com.irede.capacita.java.models;

import java.util.ArrayList;

public abstract class User {
    private int id;
    private String name;
    private String email;
    private int maxBooks = 5;
    private int currBooks = 0;
    private ArrayList<Book> books = new ArrayList<Book>();

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }

    public int getCurrBooks() {
        return currBooks;
    }

    public void setCurrBooks(int currBooks) {
        this.currBooks = currBooks;
    }

    public int getMaxBooks() {
        return maxBooks;
    }

    public void setMaxBooks(int maxBooks) {
        this.maxBooks = maxBooks;
    }

    User(String name, String email){
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "User [id=" + id + ", nome=" + name + ", e-mail=" + email + ", limite de livro para alugar=" + maxBooks + ", total de livros alugados="
                + currBooks;
    }

    
}
