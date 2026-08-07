package com.irede.capacita.java.exceptions.validators;

import com.irede.capacita.java.exceptions.NullBookException;
import com.irede.capacita.java.models.Book;

public class NullBookValidator {
    public static void validator(Book book){
        if (book == null) throw new NullBookException("livro inválido");
    }
}
