package com.kce.in;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Library {

    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    // Add Book
    public void addBook(int id, String title, String author, int copies) {
        if (findBook(id) != null) {
            System.out.println("Book ID already exists.");
            return;
        }
        books.add(new Book(id, title, author, copies));
        System.out.println("Book added successfully.");
    }

    // Register Member
    public void registerMember(int id, String name) {
        if (findMember(id) != null) {
            System.out.println("Member ID already exists.");
            return;
        }
        members.add(new Member(id, name));
        System.out.println("Member registered successfully.");
    }

    // Borrow Book
    public void borrowBook(int memberId, int bookId) {
        Member member = findMember(memberId);
        Book book = findBook(bookId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (member.getBorrowedBooks().size() >= 3) {
            System.out.println("Borrow limit reached (Max 3).");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available.");
            return;
        }

        for (BorrowRecord br : member.getBorrowedBooks()) {
            if (br.getBook().getBookId() == bookId) {
                System.out.println("Book already borrowed.");
                return;
            }
        }

        BorrowRecord record = new BorrowRecord(book);
        member.addBorrowRecord(record);
        book.decreaseCopy();

        System.out.println("Book borrowed successfully.");
    }

    // Return Book
    public void returnBook(int memberId, int bookId) {
        Member member = findMember(memberId);
        Book book = findBook(bookId);

        if (member == null || book == null) {
            System.out.println("Member or Book not found.");
            return;
        }

        BorrowRecord found = null;

        for (BorrowRecord br : member.getBorrowedBooks()) {
            if (br.getBook().getBookId() == bookId) {
                found = br;
                break;
            }
        }

        if (found == null) {
            System.out.println("This member did not borrow this book.");
            return;
        }

        LocalDate today = LocalDate.now();
        long overdueDays = ChronoUnit.DAYS.between(found.getDueDate(), today);

        if (overdueDays > 0) {
            System.out.println("Fine: Rs." + (overdueDays * 2));
        } else {
            System.out.println("No fine.");
        }

        member.removeBorrowRecord(found);
        book.increaseCopy();

        System.out.println("Book returned successfully.");
    }

    // Search Book
    public void searchBook(String keyword) {
        keyword = keyword.toLowerCase();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword)
                    || b.getAuthor().toLowerCase().contains(keyword)) {
                System.out.println("ID: " + b.getBookId() +
                        ", Title: " + b.getTitle() +
                        ", Author: " + b.getAuthor() +
                        ", Available: " + b.getAvailableCopies());
            }
        }
    }

    // Member Report
    public void memberReport(int memberId) {
        Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        for (BorrowRecord br : member.getBorrowedBooks()) {
            System.out.println("Book: " + br.getBook().getTitle()
                    + ", Borrow Date: " + br.getBorrowDate()
                    + ", Due Date: " + br.getDueDate());
        }
    }

    // Book Report
    public void bookReport(int bookId) {
        Book book = findBook(bookId);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        System.out.println("Title: " + book.getTitle());
        System.out.println("Available Copies: " + book.getAvailableCopies());

        for (Member m : members) {
            for (BorrowRecord br : m.getBorrowedBooks()) {
                if (br.getBook().getBookId() == bookId) {
                    System.out.println("Borrowed by: " + m.getName());
                }
            }
        }
    }

    // Top Borrowers
    public void topBorrowers() {
        members.sort((a, b) ->
                b.getTotalBooksEverBorrowed() - a.getTotalBooksEverBorrowed());

        for (Member m : members) {
            System.out.println(m.getName() +
                    " - Total Borrowed: " + m.getTotalBooksEverBorrowed());
        }
    }

    private Book findBook(int id) {
        for (Book b : books) {
            if (b.getBookId() == id) return b;
        }
        return null;
    }

    private Member findMember(int id) {
        for (Member m : members) {
            if (m.getMemberId() == id) return m;
        }
        return null;
    }
}