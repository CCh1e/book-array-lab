package ua.sumdu.lab4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of {@link LimitedEditionBook}.
 */
class LimitedEditionBookTest {
    private LimitedEditionBook book;

    /** Creates a valid limited edition book before each test. */
    @BeforeEach
    void setUp() {
        book = create(100, 7);
    }

    private static LimitedEditionBook create(int printRun, int copyNumber) {
        return new LimitedEditionBook("Kobzar", "Taras Shevchenko", Genre.POETRY, "Fisher",
                1840, 114, 250.0, CoverType.HARD, 450, printRun, copyNumber);
    }

    /** Attributes of all hierarchy levels are stored in the object. */
    @Test
    void shouldCreateLimitedEditionBookWithValidData() {
        assertEquals("Kobzar", book.getTitle());
        assertEquals(CoverType.HARD, book.getCover());
        assertEquals(100, book.getPrintRun());
        assertEquals(7, book.getCopyNumber());
    }

    /** The copy number must belong to a positive print run. */
    @Test
    void shouldThrowExceptionWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class, () -> create(0, 1));
        assertThrows(IllegalArgumentException.class, () -> create(100, 0));
        assertThrows(IllegalArgumentException.class, () -> create(100, 101));
    }

    /** Setters keep the copy number within the print run. */
    @Test
    void shouldThrowExceptionWhenInvalidValueInSetter() {
        assertThrows(IllegalArgumentException.class, () -> book.setCopyNumber(101));
        assertThrows(IllegalArgumentException.class, () -> book.setPrintRun(6));
        assertEquals(100, book.getPrintRun());
        assertEquals(7, book.getCopyNumber());
    }

    /** An edition is rare up to the limit inclusive. */
    @Test
    void shouldDetectRareEdition() {
        assertTrue(book.isRare());
        book.setPrintRun(LimitedEditionBook.RARE_PRINT_RUN + 1);
        assertFalse(book.isRare());
    }

    /** Equality takes the print run and the copy number into account. */
    @Test
    void shouldCompareOwnAttributes() {
        assertEquals(create(100, 7), book);
        assertEquals(create(100, 7).hashCode(), book.hashCode());
        assertNotEquals(create(100, 8), book);
        assertNotEquals(create(200, 7), book);
    }
}
