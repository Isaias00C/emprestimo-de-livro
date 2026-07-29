package com.irede.capacita.java.models;

public class Professor extends User{
    Professor(String name, String email){
        super(name, email);
        setMaxBooks(8);
    }
}
