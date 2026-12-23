package ua.sumdu.lab4;

/**
 * Fixed set of book genres.
 */
public enum Genre {
    /** Poems and poetry collections. */
    POETRY("Poetry"),
    /** Novels and other fiction. */
    NOVEL("Novel"),
    /** Fantasy. */
    FANTASY("Fantasy"),
    /** Detective stories. */
    DETECTIVE("Detective"),
    /** Scientific and educational books. */
    SCIENCE("Science"),
    /** Books about history. */
    HISTORY("History"),
    /** Books for children. */
    CHILDREN("Children"),
    /** Any other genre. */
    OTHER("Other");

    private final String displayName;

    /**
     * Creates a genre.
     *
     * @param displayName name shown to the user
     */
    Genre(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Returns the name shown to the user.
     *
     * @return genre name
     */
    @Override
    public String toString() {
        return displayName;
    }
}
