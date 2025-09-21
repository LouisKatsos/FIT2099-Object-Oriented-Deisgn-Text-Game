package game.capabilities;

/**
 * Use this enum to represent abilities.
 * Example #1: if the player is capable jumping over walls, you can attach Ability.WALL_JUMP to the player class
 *
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * @author Lucas Chan
 * @author Vincent Ngo
 * @author Louis Katsos
 * @author Anthony Wilson
 */
public enum Ability {
    /**
     * Indicates that an Item is capable of curing
     */
    CURE,
    /**
     * Indicates that an entity is blessed
     */
    BLESSED,
    /**
     * Indicates that an actor can consume things
     */
    EAT,
    /**
     * Indicates that an entity can be watered
     */
    WATERABLE,
    /**
     * Indicates that a ground holds a liquid
     */
    HAS_LIQUID,
    /**
     * Indicates that an actor can give things other creatures
     */
    GIFT
}
