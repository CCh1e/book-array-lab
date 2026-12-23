package ua.sumdu.lab4;

import java.util.ArrayList;
import java.util.List;

/**
 * A library that aggregates books. Books are created outside the library
 * and can exist without it.
 */
public class Library {
    private final String name;
    private final List<Book> books = new ArrayList<>();

    /**
     * Creates an empty library.
     *
     * @param name library name
     * @throws IllegalArgumentException if the name is empty
     */
    public Library(String name) {
        this.name = Book.checkText(name, "Library name");
    }

    /**
     * Returns the library name.
     *
     * @return library name
     */
    public String getName() {
        return name;
    }

    /**
     * Adds an existing book to the library.
     *
     * @param book book to add
     * @throws IllegalArgumentException if the book is {@code null}
     */
    public void addBook(Book book) {
        books.add(Book.checkBook(book));
    }

    /**
     * Returns the books of the library.
     *
     * @return new list with the same books, changing it does not affect the library
     */
    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }

    /**
     * Returns the library name and the numbered list of its books.
     *
     * @return library description
     */
    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("Library '" + name + "', books: " + books.size());
        for (int i = 0; i < books.size(); i++) {
            text.append(System.lineSeparator()).append(i + 1).append(". ").append(books.get(i));
        }
        return text.toString();
    }
}
