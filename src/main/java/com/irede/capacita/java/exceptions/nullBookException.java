package com.irede.capacita.java.exceptions;

import com.irede.capacita.java.models.Book;

public class nullBookException extends RuntimeException{
    nullBookException(String message){
        super(message);
    }

    public void validator(Book book){
        if(book == null) throw new nullBookException("livro invalido");
    }
}
