package game.capabilities;

/**
 * Use this enum to classify gifts.
 *
 * Created by:
 * @author Anthony Wilson
 */
public enum GiftType {
    /**
     * A universally disliked gift. Unlikely to increase affection.
     */
    GARBAGE,
    /**
     * A universally liked gift. Likely to increase affection.
     */
    UNIVERSAL_POSITIVE,
    /**
     * A food gift that livestock (such as {@link game.actors.OmenSheep} or {@link game.actors.Cow}s) will like.
     */
    LIVESTOCK_FOOD,
    /**
     * A treat that {@link game.actors.Dog}s are likely to like.
     */
    DOG_TREAT
}
