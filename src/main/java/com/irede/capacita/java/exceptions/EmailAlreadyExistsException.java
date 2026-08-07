package com.irede.capacita.java.exceptions;

public class EmailAlreadyExistsException extends AlreadyExistsException{

    public EmailAlreadyExistsException(String email) {
        super("email", email);
    }
    
}
