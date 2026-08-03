package com.irede.capacita.java.controllers;

import java.util.ArrayList;

import com.irede.capacita.java.models.Book;
import com.irede.capacita.java.models.User;
import com.irede.capacita.java.services.LendService;

public class UserController {
    LendService service = new LendService();
    
    public void getBooksByUser(User user){
        ArrayList<Book> books = user.getBooks();
        int n = books.size();
        
        for (int i = 0; i < n; i++){
            Book book = books.get(i);
            System.out.println(book.toString());
        }
    }
    
    public void lendBookToUser(User destinatary, Book book){
        service.lendBookFromLibrary(destinatary, book);
    }

    public void lendBookToUser(User origin, User destinatary, Book book){
        service.lendBookFromAnotherUser(origin, destinatary, book);
    }

    public void returnBookToLibrary(User user, Book book){
        service.returnBookToLibrary(user, book);
    }
    
    public void getUserStatus(User user){
        user.toString();
    }
}
