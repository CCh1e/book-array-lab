package ua.sumdu.lab4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Year;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests of {@link Book} validation in the constructor and setters.
 */
class BookTest {
    private Book book;

    /** Creates a valid book before each test. */
    @BeforeEach
    void setUp() {
        book = new Book("Kobzar", "Taras Shevchenko", Genre.POETRY, "Fisher", 1840, 114, 250.0);
    }

    /** Valid constructor arguments are stored in the object. */
    @Test
    void shouldCreateBookWithValidData() {
        assertEquals("Kobzar", book.getTitle());
        assertEquals("Taras Shevchenko", book.getAuthor());
        assertEquals(Genre.POETRY, book.getGenre());
        assertEquals("Fisher", book.getPublisher());
        assertEquals(1840, book.getYear());
        assertEquals(114, book.getPages());
        assertEquals(250.0, book.getPrice());
    }

    /** The constructor rejects each invalid argument. */
    @Test
    void shouldThrowExceptionWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class,
                () -> new Book("", "Author", Genre.NOVEL, "Publisher", 2000, 100, 10.0));
        assertThrows(IllegalArgumentException.class,
                () -> new Book("Title", null, Genre.NOVEL, "Publisher", 2000, 100, 10.0));
        assertThrows(IllegalArgumentException.class,
                () -> new Book("Title", "Author", null, "Publisher", 2000, 100, 10.0));
        assertThrows(IllegalArgumentException.class,
                () -> new Book("Title", "Author", Genre.NOVEL, "", 2000, 100, 10.0));
        assertThrows(IllegalArgumentException.class,
                () -> new Book("Title", "Author", Genre.NOVEL, "Publisher", 0, 100, 10.0));
        assertThrows(IllegalArgumentException.class,
                () -> new Book("Title", "Author", Genre.NOVEL, "Publisher", 2000, -5, 10.0));
        assertThrows(IllegalArgumentException.class,
                () -> new Book("Title", "Author", Genre.NOVEL, "Publisher", 2000, 100, -1.0));
    }

    /** The copy is equal to the original but does not depend on it. */
    @Test
    void shouldCreateIndependentCopy() {
        Book copy = new Book(book);
        assertNotSame(book, copy);
        assertEquals(book, copy);

        copy.setTitle("Haidamaky");
        assertEquals("Kobzar", book.getTitle());
    }

    /** The copy constructor rejects null. */
    @Test
    void shouldThrowExceptionWhenCopyingNull() {
        assertThrows(IllegalArgumentException.class, () -> new Book(null));
    }

    /** Both constructors increase the counter by one. */
    @Test
    void shouldCountCreatedBooks() {
        int before = Book.getCreatedCount();
        new Book("Title", "Author", Genre.NOVEL, "Publisher", 2000, 100, 10.0);
        new Book(book);
        assertEquals(before + 2, Book.getCreatedCount());
    }

    /** A failed creation does not change the counter. */
    @Test
    void shouldNotCountInvalidBooks() {
        int before = Book.getCreatedCount();
        assertThrows(IllegalArgumentException.class,
                () -> new Book("Title", "Author", Genre.NOVEL, "Publisher", 2000, 100, -1.0));
        assertEquals(before, Book.getCreatedCount());
    }

    /** Text setters reject empty and blank values, the genre setter rejects null. */
    @Test
    void shouldThrowExceptionWhenEmptyValueInSetter() {
        assertThrows(IllegalArgumentException.class, () -> book.setTitle(""));
        assertThrows(IllegalArgumentException.class, () -> book.setAuthor("   "));
        assertThrows(IllegalArgumentException.class, () -> book.setGenre(null));
        assertThrows(IllegalArgumentException.class, () -> book.setPublisher(""));
    }

    /** The year setter rejects zero and future years. */
    @Test
    void shouldThrowExceptionWhenInvalidYearInSetter() {
        assertThrows(IllegalArgumentException.class, () -> book.setYear(0));
        assertThrows(IllegalArgumentException.class,
                () -> book.setYear(Year.now().getValue() + 1));
    }

    /** The pages setter rejects values outside the range and keeps the old value. */
    @Test
    void shouldThrowExceptionWhenInvalidPagesInSetter() {
        assertThrows(IllegalArgumentException.class, () -> book.setPages(-1));
        assertThrows(IllegalArgumentException.class, () -> book.setPages(Book.MAX_PAGES + 1));
        assertEquals(114, book.getPages());
    }

    /** The price setter rejects negative and non-finite values. */
    @Test
    void shouldThrowExceptionWhenInvalidPriceInSetter() {
        assertThrows(IllegalArgumentException.class, () -> book.setPrice(-0.01));
        assertThrows(IllegalArgumentException.class, () -> book.setPrice(Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> book.setPrice(Double.POSITIVE_INFINITY));
    }
}
