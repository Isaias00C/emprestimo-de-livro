package com.irede.capacita.java;

import java.util.Scanner;

import com.irede.capacita.java.controllers.UserController;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static UserController controller = new UserController();
    
    public static void main(String[] args) {
        System.out.println("------BIBLIOTECA------");
        
        System.out.println("Cadastro");
        System.out.print("Qual o seu cargo (1. Aluno; 2.Professor): ");
        int role = sc.nextInt();
        sc.nextLine(); // pega o buffer

        System.out.print("Email (Ex.: joao@email.com): ");
        String email = sc.nextLine();

        while (true) {
            System.out.println("------MENU------");
            System.out.println("1. Pegar livro emprestado. ");
            System.out.println("2. Pegar livro emprestado de outra pessoa. ");
            System.out.println("3. Devolver livro. ");
            System.out.println("4. Devolver todos os livros. ");
            System.out.println("5. Ver status. ");
            System.out.println("6. Trocar de conta. ");
            System.out.println("0. Sair. ");
            
            int choice = sc.nextInt();

            switch(choice){
                case 1 -> lendBookByLibrary();
                case 2 -> lendBookByAnotherUser();
                case 3 -> returnBookToLibrary();
                case 4 -> returnAllBooks();
                case 5 -> getStatusByEmail();
                case 6 -> switchAccount();
                case 0 -> { return; }
                default -> { return; }
            }
        }
    }

    private static Object switchAccount() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'switchAccount'");
    }

    private static Object getStatusByEmail() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getStatusByEmail'");
    }

    private static Object returnAllBooks() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'returnAllBooks'");
    }

    private static Object returnBookToLibrary() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'returnBookToLibrary'");
    }

    private static Object lendBookByAnotherUser() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'lendBookByAnotherUser'");
    }

    private static void lendBookByLibrary() {
        System.out.print("Titulo do Livro: ");
        String title = sc.nextLine();
        

    }
}