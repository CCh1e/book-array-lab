package ua.sumdu.lab4;

import java.util.Objects;

/**
 * A printed book. Extends {@link Book} with a cover type and a weight.
 */
public class PaperBook extends Book {
    private CoverType cover;
    private int weight;

    /**
     * Creates a paper book.
     *
     * @param title     book title
     * @param author    book author
     * @param genre     book genre
     * @param publisher publishing house
     * @param year      publication year
     * @param pages     number of pages
     * @param price     price
     * @param cover     cover type
     * @param weight    weight in grams
     * @throws IllegalArgumentException if any argument is invalid
     */
    public PaperBook(String title, String author, Genre genre, String publisher,
                     int year, int pages, double price, CoverType cover, int weight) {
        super(title, author, genre, publisher, year, pages, price);
        this.cover = checkCover(cover);
        this.weight = checkWeight(weight);
    }

    /**
     * Checks that a cover type is present.
     *
     * @param cover cover type to check
     * @return the same cover type
     * @throws IllegalArgumentException if the cover type is {@code null}
     */
    static CoverType checkCover(CoverType cover) {
        if (cover == null) {
            throw new IllegalArgumentException("Cover type cannot be null.");
        }
        return cover;
    }

    /**
     * Checks a weight.
     *
     * @param weight weight in grams to check
     * @return the same weight
     * @throws IllegalArgumentException if the weight is not positive
     */
    static int checkWeight(int weight) {
        if (weight < 1) {
            throw new IllegalArgumentException("Weight must be a positive number.");
        }
        return weight;
    }

    /**
     * Returns the cover type.
     *
     * @return cover type
     */
    public CoverType getCover() {
        return cover;
    }

    /**
     * Changes the cover type.
     *
     * @param cover new cover type
     * @throws IllegalArgumentException if the cover type is {@code null}
     */
    public void setCover(CoverType cover) {
        this.cover = checkCover(cover);
    }

    /**
     * Returns the weight.
     *
     * @return weight in grams
     */
    public int getWeight() {
        return weight;
    }

    /**
     * Changes the weight.
     *
     * @param weight new weight in grams
     * @throws IllegalArgumentException if the weight is not positive
     */
    public void setWeight(int weight) {
        this.weight = checkWeight(weight);
    }

    /**
     * Returns a text representation with the common and paper book attributes.
     *
     * @return paper book description
     */
    @Override
    public String toString() {
        return String.format("PaperBook{%s, cover='%s', weight=%d g}",
                super.toString(), cover, weight);
    }

    /**
     * Compares paper books by all attributes.
     *
     * @param o object to compare with
     * @return {@code true} if all attributes are equal
     */
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        PaperBook other = (PaperBook) o;
        return cover == other.cover && weight == other.weight;
    }

    /**
     * Returns a hash code consistent with {@link #equals(Object)}.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), cover, weight);
    }
}
