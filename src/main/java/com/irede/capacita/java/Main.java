package com.irede.capacita.java;

import java.util.Scanner;

import com.irede.capacita.java.controllers.UserController;
import com.irede.capacita.java.models.User;
import com.irede.capacita.java.repository.Repository;
import com.irede.capacita.java.models.Student;
import com.irede.capacita.java.models.Book;
import com.irede.capacita.java.models.Professor;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static UserController controller = new UserController();
    static Repository repo = new Repository();
    
    public static void main(String[] args) {
        System.out.println("------BIBLIOTECA------");
        
        System.out.println("Cadastro");
        System.out.print("Qual o seu cargo (1. Aluno; 2.Professor): ");
        int role = sc.nextInt();
        sc.nextLine(); // pega o buffer

        
        System.out.print("Nome: ");
        String name = sc.nextLine();
        System.out.print("Email (Ex.: joao@email.com): ");
        String email = sc.nextLine();

        User root;

        if(role == 1){
            root = new Student(name, email);
            repo.addUserToRepo(root, email);
        }else {
            root = new Professor(name, email);
            repo.addUserToRepo(root, email);
        }

        while (true) {
            System.out.println("------MENU------");
            System.out.println("1. Adicionar livro à biblioteca. ");
            System.out.println("2. Pegar livro emprestado. ");
            System.out.println("3. Pegar livro emprestado de outra pessoa. ");
            System.out.println("4. Devolver livro. ");
            System.out.println("5. Devolver todos os livros. ");
            System.out.println("6. Ver status. ");
            System.out.println("7. Trocar de conta. ");
            System.out.println("0. Sair. ");
            
            int choice = sc.nextInt();

            switch(choice){
                case 1 -> CreateBook();
                case 2 -> lendBookByLibrary(root);
                case 3 -> lendBookByAnotherUser(root);
                case 4 -> returnBookToLibrary(root);
                case 5 -> returnAllBooks(root);
                case 6 -> getStatusByEmail(root);
                case 7 -> switchAccount(root);
                case 0 -> { return; }
                default -> { return; }
            }
        }
    }

    private static void CreateBook() {
        System.out.print("Titulo do livro: ");
        String title = sc.nextLine();
        System.out.print("Autor do Livro: ");
        String author = sc.nextLine();
        repo.addBookOnLibrary(title, author);
    }

    private static void switchAccount(User root) {
        System.out.print("Nome: ");
        String name = sc.nextLine();
        System.out.print("E-mail: ");
        String email = sc.nextLine();
        
        System.out.print("1. Professor / 2. Aluno: ");
        int choice = sc.nextInt();

        if(choice == 1){
            root = new Professor(name, email);
        }else if(choice == 2){
            root = new Student(name, email);
        }

        repo.addUserToRepo(root, email);
    }

    private static void getStatusByEmail(User root) {
        controller.getUserStatus(root);
    }

    private static void returnAllBooks(User root) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'returnAllBooks'");
    }

    private static void returnBookToLibrary(User root) {
        System.out.print("Titulo do livro que será devolvido: ");
        String title = sc.nextLine();
        
        Book book = repo.findBookByTitle(title);

        controller.returnBookToLibrary(root, book);
    }

    private static void lendBookByAnotherUser(User root) {
        System.out.print("Email do destinatário do livro: ");
        String email = sc.nextLine();

        User destinatary = repo.findUserByEmail(email);

        System.out.print("Titulo do livro: ");
        String title = sc.nextLine();

        Book book = repo.findBookByTitle(title);

        controller.lendBookToUser(root, destinatary, book);
    }

    private static void lendBookByLibrary(User root) {
        System.out.print("Titulo do Livro: ");
        String title = sc.nextLine();

        Book book = repo.findBookByTitle(title);

        controller.lendBookToUser(root, book);
    }
}