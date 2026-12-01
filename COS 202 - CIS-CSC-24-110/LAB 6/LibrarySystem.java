//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 6.7


class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    @Override
    public String toString() {
        String status = isAvailable ? "Available" : "Borrowed";
        return "\"" + title + "\" by " + author + " [ISBN: " + isbn + "] - " + status;
    }
}

class Library {
    private Book[] books;
    private int count;

    public Library(int capacity) {
        books = new Book[capacity];
        count = 0;
    }

    public void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
        } else {
            System.out.println("Library is full! Cannot add: " + book.getTitle());
        }
    }

    public void borrow(String isbn) {
        for (int i = 0; i < count; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                if (books[i].isAvailable()) {
                    books[i].setAvailable(false);
                    System.out.println("Success: You borrowed \"" + books[i].getTitle() + "\".");
                } else {
                    System.out.println("Unavailable: \"" + books[i].getTitle() + "\" is already borrowed.");
                }
                return;
            }
        }
        System.out.println("Error: No book found with ISBN " + isbn + ".");
    }

    public void giveBack(String isbn) {
        for (int i = 0; i < count; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                if (!books[i].isAvailable()) {
                    books[i].setAvailable(true);
                    System.out.println("Success: You returned \"" + books[i].getTitle() + "\".");
                } else {
                    System.out.println("Notice: \"" + books[i].getTitle() + "\" was not borrowed.");
                }
                return;
            }
        }
        System.out.println("Error: No book found with ISBN " + isbn + ".");
    }

    public void displayBooks() {
        System.out.println("\n--- Library Catalog ---");
        for (int i = 0; i < count; i++) {
            System.out.println(books[i]);
        }
        System.out.println("-----------------------\n");
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Library myLibrary = new Library(5);

        myLibrary.addBook(new Book("Clean Code", "Robert C. Martin", "978-0132350884"));
        myLibrary.addBook(new Book("Effective Java", "Joshua Bloch", "978-0134685991"));
        myLibrary.addBook(new Book("The Pragmatic Programmer", "Andrew Hunt", "978-0135957059"));

        myLibrary.displayBooks();

        myLibrary.borrow("978-0134685991");
        myLibrary.borrow("978-0134685991");
        myLibrary.borrow("000-0000000000");

        myLibrary.displayBooks();

        myLibrary.giveBack("978-0134685991");
        myLibrary.giveBack("978-0134685991");

        myLibrary.displayBooks();
    }
}
