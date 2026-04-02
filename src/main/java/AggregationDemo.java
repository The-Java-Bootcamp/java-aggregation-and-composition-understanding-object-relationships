import java.util.ArrayList;
import java.util.List;

class Book {
    private final String title;
    private final String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    String getTitle() { return title; }
    String getAuthor() { return author; }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + author;
    }
}

class Library {
    private final String name;
    private final List<Book> books = new ArrayList<>();

    Library(String name) {
        this.name = name;
    }

    void addBook(Book book) { books.add(book); }
    void removeBook(Book book) { books.remove(book); }
    String getName() { return name; }
    List<Book> getBooks() { return books; }
}

public class AggregationDemo {
    public static void main(String[] args) {
        // Books created independently — not owned by any library
        Book effectiveJava = new Book("Effective Java", "Joshua Bloch");
        Book cleanCode = new Book("Clean Code", "Robert Martin");

        Library cityLibrary = new Library("City Central Library");
        Library schoolLibrary = new Library("School Library");

        cityLibrary.addBook(effectiveJava);
        cityLibrary.addBook(cleanCode);
        schoolLibrary.addBook(effectiveJava); // Same book object, two libraries

        System.out.println(cityLibrary.getName() + ": " +
                cityLibrary.getBooks().size() + " books");
        System.out.println(schoolLibrary.getName() + ": " +
                schoolLibrary.getBooks().size() + " book");

        // Remove from city library — book still exists, still in school library
        cityLibrary.removeBook(effectiveJava);
        System.out.println("\nAfter removal from city library:");
        System.out.println(cityLibrary.getName() + ": " +
                cityLibrary.getBooks().size() + " book");
        System.out.println(schoolLibrary.getName() + " still has: " +
                schoolLibrary.getBooks().get(0));
    }
}