package com.irede.capacita.java.repository;

import java.util.HashMap;
import java.util.Map;

import com.irede.capacita.java.models.Book;
import com.irede.capacita.java.models.User;

public class Repository{
    private Map<String, User> userRepo = new HashMap<String, User>();
    private Map<String, Book> bookRepo = new HashMap<String, Book>();
    
    public User findUserByEmail(String email){
        return userRepo.get(email);
    }

    public Book findBookByTitle(String title){
        return bookRepo.get(title);
    }

    
}