package ua.sumdu.lab4;

import java.util.Objects;

/**
 * A book described by its title, author, genre, publisher, publication year,
 * number of pages and price.
 */
public class Book {
    private String title;
    private String author;
    private String genre;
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
     */
    public Book(String title, String author, String genre, String publisher,
                int year, int pages, double price) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publisher = publisher;
        this.year = year;
        this.pages = pages;
        this.price = price;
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
     */
    public void setTitle(String title) {
        this.title = title;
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
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Returns the genre.
     *
     * @return book genre
     */
    public String getGenre() {
        return genre;
    }

    /**
     * Changes the genre.
     *
     * @param genre new genre
     */
    public void setGenre(String genre) {
        this.genre = genre;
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
     */
    public void setPublisher(String publisher) {
        this.publisher = publisher;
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
     */
    public void setYear(int year) {
        this.year = year;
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
     */
    public void setPages(int pages) {
        this.pages = pages;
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
     */
    public void setPrice(double price) {
        this.price = price;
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
                && Objects.equals(genre, book.genre)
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
