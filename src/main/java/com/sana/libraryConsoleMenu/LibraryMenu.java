package com.sana.libraryConsoleMenu;

import com.sana.dto.book.BookCreateRequestDto;
import com.sana.dto.book.BookResponseDto;
import com.sana.dto.book.BookUpdateRequestDto;

import com.sana.dto.borrow.BorrowResponseDto;

import com.sana.dto.member.MemberCreateRequestDto;
import com.sana.dto.member.MemberResponseDto;
import com.sana.dto.member.MemberUpdateRequestDto;

import com.sana.exception.LibraryExceptionHandler;
import com.sana.exception.LibraryExceptionHandler.LibraryException;

import com.sana.service.BookService;
import com.sana.service.BorrowService;
import com.sana.service.MemberService;

import com.sana.util.LibraryInputReader;

import java.util.List;
import java.util.Scanner;

public class LibraryMenu {

    private final Scanner scanner;

    private final BookService bookService;
    private final MemberService memberService;
    private final BorrowService borrowService;
    private final LibraryInputReader inputReader;

    public LibraryMenu(
            Scanner scanner,
            BookService bookService,
            MemberService memberService,
            BorrowService borrowService,
            LibraryExceptionHandler exceptionHandler
    ) {
        this.scanner = scanner;
        this.bookService = bookService;
        this.memberService = memberService;
        this.borrowService = borrowService;

        this.inputReader = new LibraryInputReader(
                scanner,
                exceptionHandler,
                bookService
        );
    }

    public void start() {

        boolean running = true;

        while (running) {

            showMainMenu();

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1" -> registerBook();

                case "2" -> showAllBooks();

                case "3" -> findBook();

                case "4" -> updateBook();

                case "5" -> deleteBook();

                case "6" -> registerMember();

                case "7" -> showAllMembers();

                case "8" -> findMember();

                case "9" -> updateMember();

                case "10" -> deleteMember();

                case "11" -> borrowBook();

                case "12" -> returnBook();

                case "13" -> showCurrentlyBorrowedBooks();

                case "14" -> showBookBorrowingHistory();

                case "15" -> showMemberBorrowingHistory();

                case "0" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void showMainMenu() {

        System.out.println("\n========== MAIN MENU ==========");

        System.out.println("--- BOOK MANAGEMENT ---");
        System.out.println("1. Register a Book");
        System.out.println("2. Show All Books");
        System.out.println("3. Find a Book");
        System.out.println("4. Update a Book");
        System.out.println("5. Delete a Book");

        System.out.println("\n--- MEMBER MANAGEMENT ---");
        System.out.println("6. Register a Member");
        System.out.println("7. Show All Members");
        System.out.println("8. Find a Member");
        System.out.println("9. Update a Member");
        System.out.println("10. Delete a Member");

        System.out.println("\n--- LOAN MANAGEMENT ---");
        System.out.println("11. Borrow a Book");
        System.out.println("12. Return a Book");

        System.out.println("\n--- HISTORY ---");
        System.out.println("13. Show Currently Borrowed Books");
        System.out.println("14. Show Book Borrowing History");
        System.out.println("15. Show Member Borrowing History");

        System.out.println("\n0. Exit");

        System.out.println("===============================");
    }

    private void registerBook() {

        System.out.println("\n========== REGISTER BOOK ==========");

        try {
            String title = inputReader.readRequiredString(
                    "Enter book title: ",
                    "Title",
                    150
            );

            String author = inputReader.readRequiredString(
                    "Enter author name: ",
                    "Author",
                    100
            );

            String isbn = inputReader.readIsbn(true);

            int publicationYear = inputReader.readPublicationYear();

            BookCreateRequestDto request = new BookCreateRequestDto(
                    title,
                    author,
                    isbn,
                    publicationYear
            );

            BookResponseDto response = bookService.registerBook(request);

            System.out.println("\nBook registered successfully!");
            System.out.println(response);

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showAllBooks() {

        System.out.println("\n========== ALL BOOKS ==========");

        List<BookResponseDto> books = bookService.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (BookResponseDto book : books) {
            System.out.println("-------------------------------");
            System.out.println(book);
        }

        System.out.println("-------------------------------");
        System.out.println("Total Books: " + books.size());
    }

    private void findBook() {
        System.out.println("\n========== FIND BOOK ==========");

        try {
            System.out.print("Enter book ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            BookResponseDto book = bookService.getBookById(id);

            System.out.println("\nBook found successfully!");
            System.out.println(book);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private void updateBook() {

        System.out.println("\n========== UPDATE BOOK ==========");

        try {
            System.out.print("Enter book ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            BookResponseDto existingBook = bookService.getBookById(id);

            System.out.println("\nCurrent Book Information:");
            System.out.println(existingBook);

            System.out.println("\nEnter new book information:");

            String title = inputReader.readRequiredString(
                    "Enter book title: ",
                    "Title",
                    150
            );

            String author = inputReader.readRequiredString(
                    "Enter author name: ",
                    "Author",
                    100
            );

            String isbn = inputReader.readIsbn(false);

            int publicationYear = inputReader.readPublicationYear();

            BookUpdateRequestDto request = new BookUpdateRequestDto(
                    id,
                    title,
                    author,
                    isbn,
                    publicationYear
            );

            BookResponseDto updatedBook = bookService.updateBook(request);

            System.out.println("\nBook updated successfully!");
            System.out.println(updatedBook);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteBook() {

        System.out.println("\n========== DELETE BOOK ==========");

        try {
            System.out.print("Enter book ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            BookResponseDto book = bookService.getBookById(id);

            System.out.println("\nBook Information:");
            System.out.println(book);

            System.out.print("\nAre you sure you want to delete this book? (Y/N): ");
            String confirmation = scanner.nextLine();

            if (!confirmation.equalsIgnoreCase("Y")) {
                System.out.println("Book deletion cancelled.");
                return;
            }

            bookService.deleteBook(id);

            System.out.println("\nBook deleted successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void registerMember() {

        System.out.println("\n========== REGISTER MEMBER ==========");

        try {
            String name = inputReader.readRequiredString(
                    "Enter name: ",
                    "Name",
                    150
            );

            String family = inputReader.readRequiredString(
                    "Enter family: ",
                    "Family",
                    100
            );

            int age = inputReader.readMemberAge();

            MemberCreateRequestDto request = new MemberCreateRequestDto(
                    name,
                    family,
                    age
            );

            MemberResponseDto response = memberService.registerMember(request);

            System.out.println("\nMember registered successfully!");
            System.out.println(response);

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showAllMembers() {

        System.out.println("\n========== ALL MEMBERS ==========");

        List<MemberResponseDto> members = memberService.getAllMembers();

        if (members.isEmpty()) {
            System.out.println("No members found.");
            return;
        }

        for (MemberResponseDto member: members) {
            System.out.println("-------------------------------");
            System.out.println(member);
        }

        System.out.println("-------------------------------");
        System.out.println("Total Members: " + members.size());
    }


    private void findMember() {
        System.out.println("\n========== FIND MEMBER ==========");

        try {
            System.out.print("Enter member ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            MemberResponseDto member = memberService.getMemberById(id);

            System.out.println("\nMember found successfully!");
            System.out.println(member);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void updateMember() {

        System.out.println("\n========== UPDATE MEMBER ==========");

        try {
            System.out.print("Enter member ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            MemberResponseDto existingMember = memberService.getMemberById(id);

            System.out.println("\nCurrent Member Information:");
            System.out.println(existingMember);

            System.out.println("\nEnter new Member information:");

            String name = inputReader.readRequiredString(
                    "Enter name: ",
                    "Name",
                    150
            );

            String family = inputReader.readRequiredString(
                    "Enter family: ",
                    "Family",
                    100
            );

            int age = inputReader.readMemberAge();

            MemberUpdateRequestDto request = new MemberUpdateRequestDto(
                    id,
                    name,
                    family,
                    age
            );

            MemberResponseDto updatedMember = memberService.updateMember(request);

            System.out.println("\nMember updated successfully!");
            System.out.println(updatedMember);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteMember() {

        System.out.println("\n========== DELETE MEMBER ==========");

        try {
            System.out.print("Enter member ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            MemberResponseDto member = memberService.getMemberById(id);

            System.out.println("\nMember Information:");
            System.out.println(member);

            System.out.print("\nAre you sure you want to delete this member? (Y/N): ");
            String confirmation = scanner.nextLine();

            if (!confirmation.equalsIgnoreCase("Y")) {
                System.out.println("Member deletion cancelled.");
                return;
            }

            memberService.deleteMember(id);

            System.out.println("\nMember deleted successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numeric ID.");

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void borrowBook() {

        System.out.println("\n--- BORROW A BOOK ---");

        try {
            System.out.print("Enter Book ID: ");
            Long bookId = Long.parseLong(scanner.nextLine());

            System.out.print("Enter Member ID: ");
            Long memberId = Long.parseLong(scanner.nextLine());

            BorrowResponseDto loan = borrowService.borrowBook(bookId, memberId);

            System.out.println("\nBook borrowed successfully!");
            System.out.println("Loan ID: " + loan.getId());
            System.out.println("Book ID: " + loan.getBookId());
            System.out.println("Member ID: " + loan.getMemberId());
            System.out.println("Borrow Date: " + loan.getBorrowDate());

        } catch (LibraryException | NumberFormatException e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }

    private void returnBook() {

        System.out.println("\n--- RETURN A BOOK ---");

        try {
            System.out.print("Enter Loan ID: ");
            Long loanId = Long.parseLong(scanner.nextLine());

            BorrowResponseDto loan = borrowService.returnBook(loanId);

            System.out.println("\nBook returned successfully!");
            System.out.println("Loan ID: " + loan.getId());
            System.out.println("Return Date: " + loan.getReturnDate());

        } catch (LibraryException | NumberFormatException e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }

    private void showCurrentlyBorrowedBooks() {

        try {
            List<BorrowResponseDto> loans = borrowService.getCurrentlyBorrowedBooks();

            if (loans.isEmpty()) {
                System.out.println("\nNo books are currently borrowed.");
                return;
            }

            System.out.println("\n--- CURRENTLY BORROWED BOOKS ---");

            for (BorrowResponseDto loan : loans) {

                BookResponseDto book = bookService.getBookById(loan.getBookId());

                MemberResponseDto member = memberService.getMemberById(loan.getMemberId());

                System.out.println("----------------------------------------");
                System.out.println("Loan ID: " + loan.getId());
                System.out.println("Book ID: " + book.getId());
                System.out.println("Book Title: " + book.getTitle());
                System.out.println("Member ID: " + member.getId());
                System.out.println("Member Name: " + member.getName() + " " + member.getFamily());
                System.out.println("Borrow Date: " + loan.getBorrowDate());
            }
            System.out.println("----------------------------------------");

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showBookBorrowingHistory() {

        try {
            System.out.print("\nEnter Book ID: ");
            Long bookId = Long.parseLong(scanner.nextLine());

            List<BorrowResponseDto> loans =
                    borrowService.getBookBorrowingHistory(bookId);

            if (loans.isEmpty()) {
                System.out.println("\nNo borrowing history found for this book.");
                return;
            }

            BookResponseDto book = bookService.getBookById(bookId);

            System.out.println("\n--- BOOK BORROWING HISTORY ---");
            System.out.println("Book ID: " + book.getId());
            System.out.println("Book Title: " + book.getTitle());

            for (BorrowResponseDto loan : loans) {

                MemberResponseDto member = memberService.getMemberById(loan.getMemberId());

                System.out.println("----------------------------------------");
                System.out.println("Loan ID: " + loan.getId());
                System.out.println("Member: " + member.getName() + " " + member.getFamily());
                System.out.println("Borrow Date: " + loan.getBorrowDate());
                System.out.println("Return Date: " +
                        (loan.getReturnDate() == null ? "Not Returned Yet" : loan.getReturnDate()));
            }
            System.out.println("----------------------------------------");

        } catch (NumberFormatException | LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showMemberBorrowingHistory() {

        try {
            System.out.print("\nEnter Member ID: ");
            Long memberId = Long.parseLong(scanner.nextLine());

            List<BorrowResponseDto> loans =
                    borrowService.getMemberBorrowingHistory(memberId);

            if (loans.isEmpty()) {
                System.out.println("\nNo borrowing history found for this member.");
                return;
            }

            MemberResponseDto member =
                    memberService.getMemberById(memberId);

            System.out.println("\n--- MEMBER BORROWING HISTORY ---");
            System.out.println("Member ID: " + member.getId());
            System.out.println("Member Name: " + member.getName() + " " + member.getFamily());

            for (BorrowResponseDto loan : loans) {

                BookResponseDto book = bookService.getBookById(loan.getBookId());

                System.out.println("----------------------------------------");
                System.out.println("Loan ID: " + loan.getId());
                System.out.println("Book ID: " + book.getId());
                System.out.println("Book Title: " + book.getTitle());
                System.out.println("Borrow Date: " + loan.getBorrowDate());
                System.out.println("Return Date: " +
                        (loan.getReturnDate() == null ? "Not Returned Yet" : loan.getReturnDate()));
            }
            System.out.println("----------------------------------------");

        } catch (NumberFormatException | LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
