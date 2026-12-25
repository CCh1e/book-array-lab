package ua.sumdu.lab4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests of {@link RentalEBook}.
 */
class RentalEBookTest {
    private RentalEBook book;

    /** Creates a valid rental electronic book before each test. */
    @BeforeEach
    void setUp() {
        book = create(30);
    }

    private static RentalEBook create(int rentalDays) {
        return new RentalEBook("Dune", "Frank Herbert", Genre.NOVEL, "Ace", 1965, 412, 150.0,
                FileFormat.EPUB, 2.5, rentalDays);
    }

    /** Attributes of all hierarchy levels are stored in the object. */
    @Test
    void shouldCreateRentalEBookWithValidData() {
        assertEquals("Dune", book.getTitle());
        assertEquals(FileFormat.EPUB, book.getFormat());
        assertEquals(30, book.getRentalDays());
    }

    /** The rental period must be within the allowed range. */
    @Test
    void shouldThrowExceptionWhenInvalidRentalDays() {
        assertThrows(IllegalArgumentException.class, () -> create(0));
        assertThrows(IllegalArgumentException.class,
                () -> create(RentalEBook.MAX_RENTAL_DAYS + 1));
        assertThrows(IllegalArgumentException.class, () -> book.setRentalDays(-1));
        assertEquals(30, book.getRentalDays());
    }

    /** The price per day depends on the price and the rental period. */
    @Test
    void shouldCalculatePricePerDay() {
        assertEquals(5.0, book.getPricePerDay(), 1e-9);
        book.setRentalDays(10);
        assertEquals(15.0, book.getPricePerDay(), 1e-9);
    }

    /** Equality takes the rental period into account. */
    @Test
    void shouldCompareRentalDays() {
        assertEquals(create(30), book);
        assertEquals(create(30).hashCode(), book.hashCode());
        assertNotEquals(create(31), book);
    }
}
