package com.irede.capacita.java.exceptions;

public abstract class LibraryException extends RuntimeException{
    protected LibraryException(String message){
        super(message);
    }
}
