package com.irede.capacita.java.models;

public class Student extends User{
    int maxBooks = 5;

    public Student(String name, String email) {
        super(name, email);
    }
}
