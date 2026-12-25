package ua.sumdu.lab4;

/**
 * Fixed set of paper book covers.
 */
public enum CoverType {
    /** Hard cover. */
    HARD("Hard"),
    /** Soft cover. */
    SOFT("Soft");

    private final String displayName;

    /**
     * Creates a cover type.
     *
     * @param displayName name shown to the user
     */
    CoverType(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Returns the name shown to the user.
     *
     * @return cover type name
     */
    @Override
    public String toString() {
        return displayName;
    }
}
