package com.irede.capacita.java.models;

public class Student extends User{
    int maxBooks = 5;

    Student(String name, String email) {
        super(name, email);
    }
}
