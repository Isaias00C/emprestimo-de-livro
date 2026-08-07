package com.irede.capacita.java.exceptions;

public class TitleAlreadyExistsException extends AlreadyExistsException {

    public TitleAlreadyExistsException(String title) {
        super("titulo", title);
    }
    
}
