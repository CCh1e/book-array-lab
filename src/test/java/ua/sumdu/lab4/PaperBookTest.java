package ua.sumdu.lab4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests of {@link PaperBook}.
 */
class PaperBookTest {
    private PaperBook book;

    /** Creates a valid paper book before each test. */
    @BeforeEach
    void setUp() {
        book = create(CoverType.HARD, 450);
    }

    private static PaperBook create(CoverType cover, int weight) {
        return new PaperBook("Kobzar", "Taras Shevchenko", Genre.POETRY, "Fisher", 1840, 114,
                250.0, cover, weight);
    }

    /** Inherited and own attributes are stored in the object. */
    @Test
    void shouldCreatePaperBookWithValidData() {
        assertEquals("Kobzar", book.getTitle());
        assertEquals(114, book.getPages());
        assertEquals(CoverType.HARD, book.getCover());
        assertEquals(450, book.getWeight());
    }

    /** The constructor rejects invalid own and inherited attributes. */
    @Test
    void shouldThrowExceptionWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class, () -> create(null, 450));
        assertThrows(IllegalArgumentException.class, () -> create(CoverType.SOFT, 0));
        assertThrows(IllegalArgumentException.class, () -> new PaperBook("Title", "Author",
                Genre.NOVEL, "Publisher", 2000, -5, 10.0, CoverType.SOFT, 300));
    }

    /** Setters reject invalid values and keep the old ones. */
    @Test
    void shouldThrowExceptionWhenInvalidValueInSetter() {
        assertThrows(IllegalArgumentException.class, () -> book.setCover(null));
        assertThrows(IllegalArgumentException.class, () -> book.setWeight(-1));
        assertEquals(CoverType.HARD, book.getCover());
        assertEquals(450, book.getWeight());
    }

    /** Equality takes own attributes into account. */
    @Test
    void shouldCompareOwnAttributes() {
        assertEquals(create(CoverType.HARD, 450), book);
        assertEquals(create(CoverType.HARD, 450).hashCode(), book.hashCode());
        assertNotEquals(create(CoverType.SOFT, 450), book);
        assertNotEquals(create(CoverType.HARD, 500), book);
    }
}
