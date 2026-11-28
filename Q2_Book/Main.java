class Book {
    private int bookID;
    private String title;
    private String author;
    private double price;
    static int count = 0;

    Book(int id, String title, String author, double price) {
        this.bookID = id;
        this.title = title;
        this.author = author;
        this.price = price;
        count++;
    }

    void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.printf("Price: Rs. %.2f%n", price);
    }

    static void search(Book[] books, int id) {
        for (Book b : books) {
            if (b.bookID == id) {
                b.display();
                return;
            }
        }
        System.out.println("Book not found");
    }

    static void search(Book[] books, String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                b.display();
                return;
            }
        }
        System.out.println("Book not found");
    }

    Book costlier(Book other) {
        return (this.price >= other.price) ? this : other;
    }
}

public class Main {
    public static void main(String[] args) {
        Book[] books = {
            new Book(101, "Java", "James Gosling", 500),
            new Book(102, "Python", "Guido van Rossum", 700),
            new Book(103, "C Programming", "Dennis Ritchie", 400)
        };

        System.out.println("BOOK DETAILS");
        for (Book b : books) {
            b.display();
            System.out.println();
        }

        System.out.println("SEARCH BY BOOK ID (102)");
        Book.search(books, 102);

        System.out.println("\nSEARCH BY TITLE (Java)");
        Book.search(books, "Java");

        System.out.println("\nCOSTLIER BOOK BETWEEN JAVA AND PYTHON");
        books[0].costlier(books[1]).display();

        System.out.println("\nTotal books created: " + Book.count);
    }
}
