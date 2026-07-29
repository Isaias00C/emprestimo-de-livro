package com.irede.capacita.java;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("------BIBLIOTECA------");
        
        System.out.println("Cadastro");
        System.out.print("Qual o seu cargo (1. Aluno; 2.Professor): ");
        int choice = sc.nextInt();
        sc.nextLine(); // pega o buffer

        System.out.print("Email (Ex.: joao@email.com): ");
        String email = sc.nextLine();

        
        
        while (true) {
            System.out.println("------MENU------");
            System.out.println("1. ");
        }
    }
}