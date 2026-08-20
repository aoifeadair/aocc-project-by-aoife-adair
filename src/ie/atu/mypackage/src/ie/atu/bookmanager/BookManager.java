package ie.atu.bookmanager;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Manages the collection of Book objects.
 */
public class BookManager {

    // ArrayList storing all books.
    private ArrayList<Book> books;

    // Name of the serialized database file.
    private final String fileName = "books.ser";

    /**
     * Creates a BookManager with an empty ArrayList.
     */
    public BookManager() {
        books = new ArrayList<>();
    }

    /**
     * Adds a book if its ISBN is unique.
     */
    public boolean addBook(Book book) {

        boolean exists = books.stream()
                .anyMatch(b ->
                        b.getIsbn()
                                .equalsIgnoreCase(book.getIsbn()));

        if (exists) {
            return false;
        }

        books.add(book);
        return true;
    }

    /**
     * Removes a book by ISBN.
     */
    public boolean removeBook(String isbn) {

        return books.removeIf(book ->
                book.getIsbn().equalsIgnoreCase(isbn));
    }

    /**
     * Searches for books by ISBN, title or author.
     */
    public List<Book> searchBooks(String searchTerm) {

        String search = searchTerm.toLowerCase();

        return books.stream()
                .filter(book ->
                        book.getIsbn().toLowerCase().contains(search)
                        || book.getTitle().toLowerCase().contains(search)
                        || book.getAuthor().toLowerCase().contains(search))
                .collect(Collectors.toList());
    }

    /**
     * Finds one book using its ISBN.
     */
    public Book findByIsbn(String isbn) {

        return books.stream()
                .filter(book ->
                        book.getIsbn().equalsIgnoreCase(isbn))
                .findFirst()
                .orElse(null);
    }

    /**
     * Returns the number of books.
     */
    public int getTotalBooks() {
        return books.size();
    }

    /**
     * Returns the ArrayList of books.
     */
    public ArrayList<Book> getBooks() {
        return books;
    }

    /**
     * Sorts books alphabetically by title.
     */
    public void sortByTitle() {

        books.sort(
                Comparator.comparing(Book::getTitle)
        );
    }

    /**
     * Saves books using serialization.
     */
    public void saveToFile() throws IOException {

        try (
                FileOutputStream fileOutputStream =
                        new FileOutputStream(fileName);

                ObjectOutputStream objectOutputStream =
                        new ObjectOutputStream(fileOutputStream)
        ) {

            objectOutputStream.writeObject(books);
        }
    }

    /**
     * Loads books using deserialization.
     */
    @SuppressWarnings("unchecked")
    public void loadFromFile()
            throws IOException, ClassNotFoundException {

        try (
                FileInputStream fileInputStream =
                        new FileInputStream(fileName);

                ObjectInputStream objectInputStream =
                        new ObjectInputStream(fileInputStream)
        ) {

            books =
                    (ArrayList<Book>)
                            objectInputStream.readObject();
        }
    }
}
