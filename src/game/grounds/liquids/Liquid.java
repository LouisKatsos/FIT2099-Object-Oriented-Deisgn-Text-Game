package game.grounds.liquids;

/**
 * This enum represents various types of liquids.
 * 
 * @author Louis Katsos
 */
public enum Liquid {
    /**
     * Indicates that an entity has/contains water
     */
    HAS_WATER("water"),
    /**
     * Indicates that an entity has/contains blood (as a transferable liquid)
     */
    HAS_BLOOD("blood");

    /**
     * The display name of this enum value
     */
    private final String displayName;

    /**
     * Liquid enum value constructor, to give it a display name.
     * 
     * @param displayName a string that represents this enum value
     */
    Liquid(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Return a custom string for each enum value.
     * 
     * @return the displayName of the enum value
     */
    @Override
    public String toString() {
        return displayName;
    }
}
