package com.irede.capacita.java.services;

import com.irede.capacita.java.models.Book;
import com.irede.capacita.java.models.User;

public class LendService {

    /**
     * funcao para o usuario pegar um livro emprestado da biblioteca
     * @param destinatary
     * @param book
     */
    public void lendBookFromLibrary(User destinatary, Book book){
        // TODO: exception para User
        // TODO: exception para Book
        
        if (destinatary.getBooks().size() >= destinatary.getMaxBooks()) {
            System.out.println(destinatary.getName() + " não pode mais alugar livro");
            return;
        }

        destinatary.getBooks().add(book);
    }

    /**
     * funcao para um usuario emprestar um livro para outro usuario
     * @param origin
     * @param destinatary
     * @param book
     */
    public void lendBookFromAnotherUser(User origin, User destinatary, Book book){
        // TODO: exception para User
        // TODO: exception para Book

        if(destinatary.getBooks().size() >= destinatary.getMaxBooks()){
            System.out.println(destinatary.getName() + " não pode mais alugar livro");
            return;
        }

        if(origin.getBooks().isEmpty()){
            System.out.println(origin.getName() + " não possui livros para alugar/emprestar");
        }

        origin.getBooks().remove(book);
        destinatary.getBooks().add(book);
    }


    /**
     * função para devolver um livro
     * @param user
     * @param book
     */
    public void returnBookToLibrary(User user, Book book) {
        // TODO: exception para User
        // TODO: exception para Book

        if(user.getBooks().isEmpty()){
            System.out.println(user.getName() + " não possui livros para desolver");
        }

        user.getBooks().remove(book);
    }
}
