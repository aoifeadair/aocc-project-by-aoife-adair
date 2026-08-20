package ie.atu.bookmanager;

import java.io.Serializable;

/**
 * Represents a book managed by the application.
 */
public class Book implements Serializable {

    // Required for Java serialization.
    private static final long serialVersionUID = 1L;

    // Unique ISBN identifying the book.
    private String isbn;

    // Book title.
    private String title;

    // Book author.
    private String author;

    // Publication year.
    private int year;

    // Book genre.
    private String genre;

    /**
     * Creates a Book object.
     */
    public Book(String isbn, String title, String author,
                int year, String genre) {

        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.genre = genre;
    }

    /**
     * Returns the ISBN.
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Returns the title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the author.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Returns the publication year.
     */
    public int getYear() {
        return year;
    }

    /**
     * Returns the genre.
     */
    public String getGenre() {
        return genre;
    }

    /**
     * Changes the ISBN.
     */
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    /**
     * Changes the title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Changes the author.
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Changes the publication year.
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * Changes the genre.
     */
    public void setGenre(String genre) {
        this.genre = genre;
    }

    /**
     * Returns readable book information.
     */
    @Override
    public String toString() {
        return isbn + " - " + title + " - "
                + author + " - " + year + " - " + genre;
    }
}
