import java.util.ArrayList;

class Book {
    String title;
    String author;
    String isbn;

    static ArrayList<Book> collection = new ArrayList<>();

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public static void addBook(Book book) {
        collection.add(book);
        System.out.println(book.title + " has been added to the collection.");
    }

    public static void removeBook(Book book) {
        collection.remove(book);
        System.out.println(book.title + " has been removed from the collection.");
    }

    public void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
    }

    public static void main(String[] args) {

        Book book1 = new Book(
                "The Heartfelt Advice to a Friend",
                "Ibn al-Qayyim",
                "1256");

        addBook(book1);

        System.out.println();

        book1.displayBook();

        System.out.println();

        removeBook(book1);
    }
}