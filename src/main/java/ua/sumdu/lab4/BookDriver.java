package ua.sumdu.lab4;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.function.DoubleUnaryOperator;
import java.util.function.IntUnaryOperator;

/**
 * Console driver with a menu for creating and printing books.
 */
public class BookDriver {
    private final Scanner scanner;
    private final List<Book> books = new ArrayList<>();

    /**
     * Creates a driver.
     *
     * @param scanner source of user input
     */
    public BookDriver(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Starts the program.
     *
     * @param args command line arguments, not used
     */
    public static void main(String[] args) {
        printHeader();
        try {
            new BookDriver(new Scanner(System.in)).run();
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("Input ended, program finished.");
        }
    }

    /**
     * Prints information about the program and its author.
     */
    private static void printHeader() {
        System.out.println("==============================================");
        System.out.println("Practical work 7: inheritance, polymorphism");
        System.out.println("Variant 2: Book");
        System.out.println("Author: Yevhenii Reka, group IN-42/2");
        System.out.println("==============================================");
    }

    /**
     * Shows the menu until the user chooses to exit.
     *
     * @throws NoSuchElementException if the input ends before exit is chosen
     */
    public void run() {
        while (true) {
            printMenu();
            switch (readLine("Your choice: ")) {
                case "1" -> createBook();
                case "2" -> printBooks();
                case "3" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Unknown menu item, enter a number from 1 to 3.");
            }
        }
    }

    /**
     * Prints the menu items.
     */
    private void printMenu() {
        System.out.println();
        System.out.println("1. Create a new book");
        System.out.println("2. Show all books");
        System.out.println("3. Exit");
    }

    /**
     * Reads book data and adds the new book to the list.
     */
    private void createBook() {
        try {
            String title = readText("Title");
            String author = readText("Author");
            Genre genre = readGenre();
            String publisher = readText("Publisher");
            int year = readInt("Year", Book::checkYear);
            int pages = readInt("Pages", Book::checkPages);
            double price = readDouble("Price", Book::checkPrice);
            books.add(new Book(title, author, genre, publisher, year, pages, price));
            System.out.println("Book created.");
        } catch (IllegalArgumentException e) {
            System.out.println("Book was not created: " + e.getMessage());
        }
    }

    /**
     * Prints all books. Each book is accessed through the base type,
     * so the version of {@code toString} depends on the actual object type.
     */
    private void printBooks() {
        if (books.isEmpty()) {
            System.out.println("There are no books yet.");
            return;
        }
        int number = 1;
        for (Book book : books) {
            System.out.println(number + ". " + book);
            number++;
        }
    }

    /**
     * Reads one line of input.
     *
     * @param prompt text shown before the input
     * @return entered line without leading and trailing spaces
     * @throws NoSuchElementException if there is no more input
     */
    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Reads a text value, repeating the prompt until it is not empty.
     *
     * @param fieldName field name for the prompt and error message
     * @return valid text
     */
    private String readText(String fieldName) {
        while (true) {
            try {
                return Book.checkText(readLine("  " + fieldName + ": "), fieldName);
            } catch (IllegalArgumentException e) {
                System.out.println("  Error: " + e.getMessage());
            }
        }
    }

    /**
     * Reads a whole number, repeating the prompt until it is valid.
     *
     * @param fieldName field name for the prompt and error message
     * @param check     validation that throws {@link IllegalArgumentException}
     * @return valid number
     */
    private int readInt(String fieldName, IntUnaryOperator check) {
        while (true) {
            try {
                return check.applyAsInt(Integer.parseInt(readText(fieldName)));
            } catch (NumberFormatException e) {
                System.out.println("  Error: " + fieldName + " must be a whole number.");
            } catch (IllegalArgumentException e) {
                System.out.println("  Error: " + e.getMessage());
            }
        }
    }

    /**
     * Reads the number of a list item, repeating the prompt until it is valid.
     *
     * @param fieldName field name for the prompt and error message
     * @param max       number of the last item
     * @return number from 1 to {@code max}
     */
    private int readItemNumber(String fieldName, int max) {
        return readInt(fieldName, number -> {
            if (number < 1 || number > max) {
                throw new IllegalArgumentException(fieldName + " must be from 1 to " + max + ".");
            }
            return number;
        });
    }

    /**
     * Shows all genres and reads the chosen one.
     *
     * @return chosen genre
     */
    private Genre readGenre() {
        Genre[] genres = Genre.values();
        System.out.println("  Genres:");
        for (int i = 0; i < genres.length; i++) {
            System.out.println("    " + (i + 1) + ". " + genres[i]);
        }
        return genres[readItemNumber("Genre number", genres.length) - 1];
    }

    /**
     * Reads a decimal number, repeating the prompt until it is valid.
     * Both a dot and a comma are accepted as the decimal separator.
     *
     * @param fieldName field name for the prompt and error message
     * @param check     validation that throws {@link IllegalArgumentException}
     * @return valid number
     */
    private double readDouble(String fieldName, DoubleUnaryOperator check) {
        while (true) {
            try {
                return check.applyAsDouble(Double.parseDouble(readText(fieldName).replace(',', '.')));
            } catch (NumberFormatException e) {
                System.out.println("  Error: " + fieldName + " must be a number, e.g. 199.99.");
            } catch (IllegalArgumentException e) {
                System.out.println("  Error: " + e.getMessage());
            }
        }
    }
}
