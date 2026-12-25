package ua.sumdu.lab4;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of working with derived books through the base type {@link Book}.
 */
class PolymorphismTest {
    private final Book book = new Book("Title", "Author", Genre.NOVEL, "Publisher",
            2000, 100, 10.0);
    private final Book eBook = new EBook("Title", "Author", Genre.NOVEL, "Publisher",
            2000, 100, 10.0, FileFormat.PDF, 1.5);
    private final Book paperBook = new PaperBook("Title", "Author", Genre.NOVEL, "Publisher",
            2000, 100, 10.0, CoverType.SOFT, 300);
    private final Book rentalEBook = new RentalEBook("Title", "Author", Genre.NOVEL,
            "Publisher", 2000, 100, 10.0, FileFormat.PDF, 1.5, 5);
    private final Book limitedBook = new LimitedEditionBook("Title", "Author", Genre.NOVEL,
            "Publisher", 2000, 100, 10.0, CoverType.SOFT, 300, 50, 3);

    /** Each object in the common list uses its own version of toString. */
    @Test
    void shouldCallOverriddenToString() {
        List<Book> books = new ArrayList<>();
        books.add(book);
        books.add(eBook);
        books.add(paperBook);
        books.add(rentalEBook);
        books.add(limitedBook);

        String[] prefixes = {"Book{title=", "EBook{Book{title=", "PaperBook{Book{title=",
            "RentalEBook{EBook{Book{title=", "LimitedEditionBook{PaperBook{Book{title="};
        for (int i = 0; i < prefixes.length; i++) {
            assertTrue(books.get(i).toString().startsWith(prefixes[i]));
        }
        assertTrue(books.get(1).toString().contains("format='PDF'"));
        assertTrue(books.get(2).toString().contains("cover='Soft', weight=300 g"));
        assertTrue(books.get(3).toString().contains("rentalDays=5"));
        assertTrue(books.get(4).toString().contains("copy=3 of 50, rare=yes"));
    }

    /** Books of different types are not equal even if common attributes are the same. */
    @Test
    void shouldNotEqualBooksOfDifferentTypes() {
        assertNotEquals(book, eBook);
        assertNotEquals(eBook, book);
        assertNotEquals(eBook, paperBook);
        assertNotEquals(eBook, rentalEBook);
        assertNotEquals(rentalEBook, eBook);
        assertNotEquals(paperBook, limitedBook);
        assertNotEquals(limitedBook, paperBook);
    }

    /** Inherited setters work for derived books through the base type. */
    @Test
    void shouldUseInheritedMethods() {
        eBook.setTitle("New title");
        assertEquals("New title", eBook.getTitle());
        assertTrue(eBook.toString().contains("title='New title'"));
    }
}
