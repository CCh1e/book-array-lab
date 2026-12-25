package ua.sumdu.lab4;

import java.util.Objects;

/**
 * An electronic book rented for a limited time. The price is paid for the whole rental period.
 */
public class RentalEBook extends EBook {
    /** Maximum allowed rental period in days. */
    static final int MAX_RENTAL_DAYS = 365;

    private int rentalDays;

    /**
     * Creates a rental electronic book.
     *
     * @param title      book title
     * @param author     book author
     * @param genre      book genre
     * @param publisher  publishing house
     * @param year       publication year
     * @param pages      number of pages
     * @param price      price of the whole rental period
     * @param format     file format
     * @param fileSize   file size in megabytes
     * @param rentalDays rental period in days
     * @throws IllegalArgumentException if any argument is invalid
     */
    public RentalEBook(String title, String author, Genre genre, String publisher,
                       int year, int pages, double price, FileFormat format, double fileSize,
                       int rentalDays) {
        super(title, author, genre, publisher, year, pages, price, format, fileSize);
        this.rentalDays = checkRentalDays(rentalDays);
    }

    /**
     * Checks a rental period.
     *
     * @param rentalDays rental period in days to check
     * @return the same rental period
     * @throws IllegalArgumentException if the period is not from 1 to {@value #MAX_RENTAL_DAYS}
     */
    static int checkRentalDays(int rentalDays) {
        if (rentalDays < 1 || rentalDays > MAX_RENTAL_DAYS) {
            throw new IllegalArgumentException(
                    "Rental days must be from 1 to " + MAX_RENTAL_DAYS + ".");
        }
        return rentalDays;
    }

    /**
     * Returns the rental period.
     *
     * @return rental period in days
     */
    public int getRentalDays() {
        return rentalDays;
    }

    /**
     * Changes the rental period.
     *
     * @param rentalDays new rental period in days
     * @throws IllegalArgumentException if the period is not from 1 to {@value #MAX_RENTAL_DAYS}
     */
    public void setRentalDays(int rentalDays) {
        this.rentalDays = checkRentalDays(rentalDays);
    }

    /**
     * Calculates the price of one rental day.
     *
     * @return price divided by the number of rental days
     */
    public double getPricePerDay() {
        return getPrice() / rentalDays;
    }

    /**
     * Returns a text representation with the electronic book and rental attributes.
     *
     * @return rental electronic book description
     */
    @Override
    public String toString() {
        return String.format("RentalEBook{%s, rentalDays=%d, pricePerDay=%.2f}",
                super.toString(), rentalDays, getPricePerDay());
    }

    /**
     * Compares rental electronic books by all attributes.
     *
     * @param o object to compare with
     * @return {@code true} if all attributes are equal
     */
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        RentalEBook other = (RentalEBook) o;
        return rentalDays == other.rentalDays;
    }

    /**
     * Returns a hash code consistent with {@link #equals(Object)}.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), rentalDays);
    }
}
