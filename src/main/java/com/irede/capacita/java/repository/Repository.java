package com.irede.capacita.java.repository;

import java.util.HashMap;
import java.util.Map;

import com.irede.capacita.java.exceptions.EmailAlreadyExistsException;
import com.irede.capacita.java.exceptions.TitleAlreadyExistsException;
import com.irede.capacita.java.exceptions.validators.NullBookValidator;
import com.irede.capacita.java.exceptions.validators.NullUserValidator;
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

    public void addBookOnLibrary(String title, String author){
        try{
            if(title.isEmpty() || author.isEmpty() || title == null || author == null) {
                throw new IllegalArgumentException("título e autor não podem ser vazios");
            }
            if(bookRepo.containsKey(title)){
                throw new TitleAlreadyExistsException(title);

            }
            Book book = new Book(title, author);
        
            NullBookValidator.validator(book);
            bookRepo.put(title, book);
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
        }
    }

    public void addUserToRepo(User user, String email){
        try{
            NullUserValidator.validator(user);
            if(email.isEmpty() || email == null){
                throw new IllegalArgumentException("email não pode ser vazio");
            }
            if(userRepo.containsKey(email)){
                throw new EmailAlreadyExistsException(email);
            }
            userRepo.put(email, user);

        }catch(RuntimeException e){
            System.out.println(e.getMessage());
            
        }
    }
}