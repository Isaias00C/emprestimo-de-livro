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

    public Boolean addBookOnLibrary(String title, String author){
        if(title.isEmpty() || author.isEmpty() || title == null || author == null) return false;
        if(userRepo.containsKey(title)){
            // TODO: cabe um exception aqui 

            System.out.println("Ja ha um livro com esse titulo");
            return false;
        }
        
        Book book = new Book(title, author);
        bookRepo.put(title, book);
        return true;
    }

    public Boolean addUserToRepo(User user, String email){
        if(user == null || email.isEmpty() || email == null){
            return false;
        }
        if(userRepo.containsKey(email)){
            // TODO: cabe uma exception aqui para verificar se ja ha um usuario usando esse email
            
            System.out.println("Já há um usuário com esse e-mail");
            return false;
        }

        userRepo.put(email, user);
        return true;
    }
}