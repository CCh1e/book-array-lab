package ua.sumdu.lab4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of {@link Library}.
 */
class LibraryTest {
    private Library library;

    /** Creates an empty library before each test. */
    @BeforeEach
    void setUp() {
        library = new Library("City library");
    }

    /** The library keeps a reference to the book created outside it. */
    @Test
    void shouldAggregateExistingBook() {
        Book book = new Book("Kobzar", "Taras Shevchenko", Genre.POETRY, "Fisher", 1840, 114, 250.0);
        library.addBook(book);
        assertEquals(1, library.getBooks().size());
        assertSame(book, library.getBooks().get(0));
    }

    /** Changing the returned list does not change the library. */
    @Test
    void shouldProtectInternalList() {
        library.addBook(new Book("Kobzar", "Taras Shevchenko", Genre.POETRY, "Fisher",
                1840, 114, 250.0));
        library.getBooks().clear();
        assertEquals(1, library.getBooks().size());
    }

    /** An empty name and a null book are rejected. */
    @Test
    void shouldThrowExceptionWhenInvalidData() {
        assertThrows(IllegalArgumentException.class, () -> new Library(" "));
        assertThrows(IllegalArgumentException.class, () -> library.addBook(null));
        assertTrue(library.getBooks().isEmpty());
    }
}
