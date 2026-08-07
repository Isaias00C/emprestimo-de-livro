package com.irede.capacita.java.exceptions.validators;

import com.irede.capacita.java.exceptions.NullUserException;
import com.irede.capacita.java.models.User;

public class NullUserValidator {
    public static void validator(User user){
        if(user == null) throw new NullUserException("usuário inválido");
    }
}
