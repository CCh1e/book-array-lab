package ua.sumdu.lab4;

import java.util.Objects;

/**
 * A paper book printed in a limited number of numbered copies.
 */
public class LimitedEditionBook extends PaperBook {
    /** Largest print run of a rare edition. */
    static final int RARE_PRINT_RUN = 100;

    private int printRun;
    private int copyNumber;

    /**
     * Creates a limited edition book.
     *
     * @param title      book title
     * @param author     book author
     * @param genre      book genre
     * @param publisher  publishing house
     * @param year       publication year
     * @param pages      number of pages
     * @param price      price
     * @param cover      cover type
     * @param weight     weight in grams
     * @param printRun   number of printed copies
     * @param copyNumber number of this copy
     * @throws IllegalArgumentException if any argument is invalid
     */
    public LimitedEditionBook(String title, String author, Genre genre, String publisher,
                              int year, int pages, double price, CoverType cover, int weight,
                              int printRun, int copyNumber) {
        super(title, author, genre, publisher, year, pages, price, cover, weight);
        this.printRun = checkPrintRun(printRun);
        this.copyNumber = checkCopyNumber(copyNumber, printRun);
    }

    /**
     * Checks a print run.
     *
     * @param printRun number of printed copies to check
     * @return the same print run
     * @throws IllegalArgumentException if the print run is not positive
     */
    static int checkPrintRun(int printRun) {
        if (printRun < 1) {
            throw new IllegalArgumentException("Print run must be a positive number.");
        }
        return printRun;
    }

    /**
     * Checks that a copy number belongs to the print run.
     *
     * @param copyNumber copy number to check
     * @param printRun   number of printed copies
     * @return the same copy number
     * @throws IllegalArgumentException if the number is not from 1 to {@code printRun}
     */
    static int checkCopyNumber(int copyNumber, int printRun) {
        if (copyNumber < 1 || copyNumber > printRun) {
            throw new IllegalArgumentException("Copy number must be from 1 to " + printRun + ".");
        }
        return copyNumber;
    }

    /**
     * Returns the print run.
     *
     * @return number of printed copies
     */
    public int getPrintRun() {
        return printRun;
    }

    /**
     * Changes the print run.
     *
     * @param printRun new number of printed copies
     * @throws IllegalArgumentException if the print run is not positive
     *                                  or is less than the number of this copy
     */
    public void setPrintRun(int printRun) {
        checkPrintRun(printRun);
        checkCopyNumber(copyNumber, printRun);
        this.printRun = printRun;
    }

    /**
     * Returns the copy number.
     *
     * @return number of this copy
     */
    public int getCopyNumber() {
        return copyNumber;
    }

    /**
     * Changes the copy number.
     *
     * @param copyNumber new number of this copy
     * @throws IllegalArgumentException if the number is not from 1 to the print run
     */
    public void setCopyNumber(int copyNumber) {
        this.copyNumber = checkCopyNumber(copyNumber, printRun);
    }

    /**
     * Checks whether the edition is rare.
     *
     * @return {@code true} if the print run is not greater than {@value #RARE_PRINT_RUN}
     */
    public boolean isRare() {
        return printRun <= RARE_PRINT_RUN;
    }

    /**
     * Returns a text representation with the paper book and edition attributes.
     *
     * @return limited edition book description
     */
    @Override
    public String toString() {
        return String.format("LimitedEditionBook{%s, copy=%d of %d, rare=%s}",
                super.toString(), copyNumber, printRun, isRare() ? "yes" : "no");
    }

    /**
     * Compares limited edition books by all attributes.
     *
     * @param o object to compare with
     * @return {@code true} if all attributes are equal
     */
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        LimitedEditionBook other = (LimitedEditionBook) o;
        return printRun == other.printRun && copyNumber == other.copyNumber;
    }

    /**
     * Returns a hash code consistent with {@link #equals(Object)}.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), printRun, copyNumber);
    }
}
