package ua.sumdu.lab4;

import java.util.Objects;

/**
 * An electronic book. Extends {@link Book} with a file format and a file size.
 */
public class EBook extends Book {
    private FileFormat format;
    private double fileSize;

    /**
     * Creates an electronic book.
     *
     * @param title     book title
     * @param author    book author
     * @param genre     book genre
     * @param publisher publishing house
     * @param year      publication year
     * @param pages     number of pages
     * @param price     price
     * @param format    file format
     * @param fileSize  file size in megabytes
     * @throws IllegalArgumentException if any argument is invalid
     */
    public EBook(String title, String author, Genre genre, String publisher,
                 int year, int pages, double price, FileFormat format, double fileSize) {
        super(title, author, genre, publisher, year, pages, price);
        this.format = checkFormat(format);
        this.fileSize = checkFileSize(fileSize);
    }

    /**
     * Checks that a file format is present.
     *
     * @param format file format to check
     * @return the same file format
     * @throws IllegalArgumentException if the format is {@code null}
     */
    static FileFormat checkFormat(FileFormat format) {
        if (format == null) {
            throw new IllegalArgumentException("File format cannot be null.");
        }
        return format;
    }

    /**
     * Checks a file size.
     *
     * @param fileSize file size in megabytes to check
     * @return the same file size
     * @throws IllegalArgumentException if the size is not positive, infinite or not a number
     */
    static double checkFileSize(double fileSize) {
        if (!Double.isFinite(fileSize) || fileSize <= 0) {
            throw new IllegalArgumentException("File size must be a positive number.");
        }
        return fileSize;
    }

    /**
     * Returns the file format.
     *
     * @return file format
     */
    public FileFormat getFormat() {
        return format;
    }

    /**
     * Changes the file format.
     *
     * @param format new file format
     * @throws IllegalArgumentException if the format is {@code null}
     */
    public void setFormat(FileFormat format) {
        this.format = checkFormat(format);
    }

    /**
     * Returns the file size.
     *
     * @return file size in megabytes
     */
    public double getFileSize() {
        return fileSize;
    }

    /**
     * Changes the file size.
     *
     * @param fileSize new file size in megabytes
     * @throws IllegalArgumentException if the size is not positive, infinite or not a number
     */
    public void setFileSize(double fileSize) {
        this.fileSize = checkFileSize(fileSize);
    }

    /**
     * Returns a text representation with the common and electronic book attributes.
     *
     * @return electronic book description
     */
    @Override
    public String toString() {
        return String.format("EBook{%s, format='%s', fileSize=%.2f MB}",
                super.toString(), format, fileSize);
    }

    /**
     * Compares electronic books by all attributes.
     *
     * @param o object to compare with
     * @return {@code true} if all attributes are equal
     */
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        EBook other = (EBook) o;
        return format == other.format && Double.compare(fileSize, other.fileSize) == 0;
    }

    /**
     * Returns a hash code consistent with {@link #equals(Object)}.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), format, fileSize);
    }
}
