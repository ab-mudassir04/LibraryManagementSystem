package com.library.app;

import java.util.Scanner;

import dao.BookDAO;
import dao.TransactionDAO;
import dao.UserDAO;
import model.Book;
import model.User;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        BookDAO bookDAO = new BookDAO();
        UserDAO userDAO = new UserDAO();
        TransactionDAO txnDAO = new TransactionDAO();

        while (true) {
            System.out.println("""
                1. Add Book
                2. Add User
                3. View Books
                4. Borrow Book
                5. Return Book
                6. Exit
                """);

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Title: "); String title = sc.nextLine();
                    System.out.print("Author: "); String author = sc.nextLine();
                    System.out.print("Quantity: "); int qty = sc.nextInt();
                    bookDAO.addBook(new Book(0, title, author, qty));
                    System.out.println("Book added!");
                }
                case 2 -> {
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Email: "); String email = sc.nextLine();
                    userDAO.addUser(new User(0, name, email));
                    System.out.println("User added!");
                }
                case 3 -> {
                    for (Book b : bookDAO.getAllBooks())
                        System.out.println(b.getBookId()+" | "+b.getTitle()+" | "+b.getAuthor()+" | "+b.getQuantity());
                }
                case 4 -> {
                    System.out.print("Book ID: "); int bid = sc.nextInt();
                    System.out.print("User ID: "); int uid = sc.nextInt();
                    if (txnDAO.borrowBook(bid, uid)) System.out.println("Borrowed successfully!");
                    else System.out.println("Cannot borrow. Book unavailable.");
                }
                case 5 -> {
                    System.out.print("Book ID: "); int bid = sc.nextInt();
                    if (txnDAO.returnBook(bid)) System.out.println("Returned successfully!");
                }
                case 6 -> {
                    System.out.println("Exiting..."); System.exit(0);
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
