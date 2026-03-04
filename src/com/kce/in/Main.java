package com.kce.in;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Book\n2.Register Member\n3.Borrow Book\n4.Return Book");
            System.out.println("5.Search Book\n6.Member Report\n7.Book Report\n8.Top Borrowers\n9.Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Book ID: ");
                    int bid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Copies: ");
                    int copies = sc.nextInt();
                    library.addBook(bid, title, author, copies);
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    int mid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    library.registerMember(mid, name);
                    break;

                case 3:
                    System.out.print("Member ID: ");
                    mid = sc.nextInt();
                    System.out.print("Book ID: ");
                    bid = sc.nextInt();
                    library.borrowBook(mid, bid);
                    break;

                case 4:
                    System.out.print("Member ID: ");
                    mid = sc.nextInt();
                    System.out.print("Book ID: ");
                    bid = sc.nextInt();
                    library.returnBook(mid, bid);
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Enter keyword: ");
                    String key = sc.nextLine();
                    library.searchBook(key);
                    break;

                case 6:
                    System.out.print("Member ID: ");
                    mid = sc.nextInt();
                    library.memberReport(mid);
                    break;

                case 7:
                    System.out.print("Book ID: ");
                    bid = sc.nextInt();
                    library.bookReport(bid);
                    break;

                case 8:
                    library.topBorrowers();
                    break;

                case 9:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}