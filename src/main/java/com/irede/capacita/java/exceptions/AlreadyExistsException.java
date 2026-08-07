package com.irede.capacita.java.exceptions;

public class AlreadyExistsException extends LibraryException{
    private final String field;
    private final String value;

    public AlreadyExistsException(String field, String value){
        super("Já existe um registro com %s '%s'".formatted(field, value));
        this.field = field;
        this.value = value;
    }

    public String getField() {
        return field;
    }

    public String getValue() {
        return value;
    }

    
}
