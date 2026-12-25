package ua.sumdu.lab4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests of {@link EBook}.
 */
class EBookTest {
    private EBook book;

    /** Creates a valid electronic book before each test. */
    @BeforeEach
    void setUp() {
        book = create(FileFormat.EPUB, 2.5);
    }

    private static EBook create(FileFormat format, double fileSize) {
        return new EBook("Dune", "Frank Herbert", Genre.NOVEL, "Ace", 1965, 412, 150.0,
                format, fileSize);
    }

    /** Inherited and own attributes are stored in the object. */
    @Test
    void shouldCreateEBookWithValidData() {
        assertEquals("Dune", book.getTitle());
        assertEquals(412, book.getPages());
        assertEquals(FileFormat.EPUB, book.getFormat());
        assertEquals(2.5, book.getFileSize());
    }

    /** The constructor rejects invalid own and inherited attributes. */
    @Test
    void shouldThrowExceptionWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class, () -> create(null, 2.5));
        assertThrows(IllegalArgumentException.class, () -> create(FileFormat.PDF, 0));
        assertThrows(IllegalArgumentException.class, () -> new EBook("", "Author", Genre.NOVEL,
                "Publisher", 2000, 100, 10.0, FileFormat.PDF, 1.0));
    }

    /** Setters reject invalid values and keep the old ones. */
    @Test
    void shouldThrowExceptionWhenInvalidValueInSetter() {
        assertThrows(IllegalArgumentException.class, () -> book.setFormat(null));
        assertThrows(IllegalArgumentException.class, () -> book.setFileSize(-1));
        assertThrows(IllegalArgumentException.class, () -> book.setFileSize(Double.NaN));
        assertEquals(FileFormat.EPUB, book.getFormat());
        assertEquals(2.5, book.getFileSize());
    }

    /** Equality takes own attributes into account. */
    @Test
    void shouldCompareOwnAttributes() {
        assertEquals(create(FileFormat.EPUB, 2.5), book);
        assertEquals(create(FileFormat.EPUB, 2.5).hashCode(), book.hashCode());
        assertNotEquals(create(FileFormat.PDF, 2.5), book);
        assertNotEquals(create(FileFormat.EPUB, 3.0), book);
    }
}
