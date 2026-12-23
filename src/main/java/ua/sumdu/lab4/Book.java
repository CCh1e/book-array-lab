package ua.sumdu.lab4;

import java.time.Year;
import java.util.Objects;

/**
 * A book described by its title, author, genre, publisher, publication year,
 * number of pages and price.
 */
public class Book {
    /** Maximum allowed number of pages. */
    static final int MAX_PAGES = 100_000;

    /** Number of successfully created books, including copies. */
    private static int createdCount;

    private String title;
    private String author;
    private Genre genre;
    private String publisher;
    private int year;
    private int pages;
    private double price;

    /**
     * Creates a book.
     *
     * @param title     book title
     * @param author    book author
     * @param genre     book genre
     * @param publisher publishing house
     * @param year      publication year
     * @param pages     number of pages
     * @param price     price
     * @throws IllegalArgumentException if any argument is invalid
     */
    public Book(String title, String author, Genre genre, String publisher,
                int year, int pages, double price) {
        this.title = checkText(title, "Title");
        this.author = checkText(author, "Author");
        this.genre = checkGenre(genre);
        this.publisher = checkText(publisher, "Publisher");
        this.year = checkYear(year);
        this.pages = checkPages(pages);
        this.price = checkPrice(price);
        createdCount++;
    }

    /**
     * Creates a copy of another book.
     *
     * @param other book to copy
     * @throws IllegalArgumentException if the book is {@code null}
     */
    public Book(Book other) {
        this(checkBook(other).title, other.author, other.genre, other.publisher,
                other.year, other.pages, other.price);
    }

    /**
     * Returns how many books have been created since the program started.
     *
     * @return number of created books, including copies
     */
    public static int getCreatedCount() {
        return createdCount;
    }

    /**
     * Checks that a book is present.
     *
     * @param book book to check
     * @return the same book
     * @throws IllegalArgumentException if the book is {@code null}
     */
    static Book checkBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null.");
        }
        return book;
    }

    /**
     * Checks that a text value is not empty.
     *
     * @param value     value to check
     * @param fieldName field name for the error message
     * @return the value without leading and trailing spaces
     * @throws IllegalArgumentException if the value is {@code null} or blank
     */
    static String checkText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    /**
     * Checks that a genre is present.
     *
     * @param genre genre to check
     * @return the same genre
     * @throws IllegalArgumentException if the genre is {@code null}
     */
    static Genre checkGenre(Genre genre) {
        if (genre == null) {
            throw new IllegalArgumentException("Genre cannot be null.");
        }
        return genre;
    }

    /**
     * Checks a publication year.
     *
     * @param year year to check
     * @return the same year
     * @throws IllegalArgumentException if the year is less than 1 or in the future
     */
    static int checkYear(int year) {
        int currentYear = Year.now().getValue();
        if (year < 1 || year > currentYear) {
            throw new IllegalArgumentException("Year must be from 1 to " + currentYear + ".");
        }
        return year;
    }

    /**
     * Checks a number of pages.
     *
     * @param pages number of pages to check
     * @return the same number of pages
     * @throws IllegalArgumentException if the number is not from 1 to {@value #MAX_PAGES}
     */
    static int checkPages(int pages) {
        if (pages < 1 || pages > MAX_PAGES) {
            throw new IllegalArgumentException("Pages must be from 1 to " + MAX_PAGES + ".");
        }
        return pages;
    }

    /**
     * Checks a price.
     *
     * @param price price to check
     * @return the same price
     * @throws IllegalArgumentException if the price is negative, infinite or not a number
     */
    static double checkPrice(double price) {
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Price must be a non-negative number.");
        }
        return price;
    }

    /**
     * Returns the title.
     *
     * @return book title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Changes the title.
     *
     * @param title new title
     * @throws IllegalArgumentException if the title is empty
     */
    public void setTitle(String title) {
        this.title = checkText(title, "Title");
    }

    /**
     * Returns the author.
     *
     * @return book author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Changes the author.
     *
     * @param author new author
     * @throws IllegalArgumentException if the author is empty
     */
    public void setAuthor(String author) {
        this.author = checkText(author, "Author");
    }

    /**
     * Returns the genre.
     *
     * @return book genre
     */
    public Genre getGenre() {
        return genre;
    }

    /**
     * Changes the genre.
     *
     * @param genre new genre
     * @throws IllegalArgumentException if the genre is {@code null}
     */
    public void setGenre(Genre genre) {
        this.genre = checkGenre(genre);
    }

    /**
     * Returns the publisher.
     *
     * @return publishing house
     */
    public String getPublisher() {
        return publisher;
    }

    /**
     * Changes the publisher.
     *
     * @param publisher new publishing house
     * @throws IllegalArgumentException if the publisher is empty
     */
    public void setPublisher(String publisher) {
        this.publisher = checkText(publisher, "Publisher");
    }

    /**
     * Returns the publication year.
     *
     * @return publication year
     */
    public int getYear() {
        return year;
    }

    /**
     * Changes the publication year.
     *
     * @param year new publication year
     * @throws IllegalArgumentException if the year is less than 1 or in the future
     */
    public void setYear(int year) {
        this.year = checkYear(year);
    }

    /**
     * Returns the number of pages.
     *
     * @return number of pages
     */
    public int getPages() {
        return pages;
    }

    /**
     * Changes the number of pages.
     *
     * @param pages new number of pages
     * @throws IllegalArgumentException if the number is not from 1 to {@value #MAX_PAGES}
     */
    public void setPages(int pages) {
        this.pages = checkPages(pages);
    }

    /**
     * Returns the price.
     *
     * @return price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Changes the price.
     *
     * @param price new price
     * @throws IllegalArgumentException if the price is negative, infinite or not a number
     */
    public void setPrice(double price) {
        this.price = checkPrice(price);
    }

    /**
     * Returns a text representation with all attributes.
     *
     * @return book description
     */
    @Override
    public String toString() {
        return String.format("Book{title='%s', author='%s', genre='%s', publisher='%s', "
                        + "year=%d, pages=%d, price=%.2f}",
                title, author, genre, publisher, year, pages, price);
    }

    /**
     * Compares books by all attributes.
     *
     * @param o object to compare with
     * @return {@code true} if all attributes are equal
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Book book = (Book) o;
        return year == book.year
                && pages == book.pages
                && Double.compare(price, book.price) == 0
                && Objects.equals(title, book.title)
                && Objects.equals(author, book.author)
                && genre == book.genre
                && Objects.equals(publisher, book.publisher);
    }

    /**
     * Returns a hash code consistent with {@link #equals(Object)}.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(title, author, genre, publisher, year, pages, price);
    }
}
