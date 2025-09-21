package game.actors;

/**
 * Use this enum class to represent a status.
 * Example #1: if the player is sleeping, you can attack a Status.SLEEP to the player class
 *
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author Louis Katsos
 * @author Lucas Chan
 * @author Oksana Bednina
 * @author Anthony Wilson
 */
public enum Status {
    /**
     * Indicates that an actor is hostile to enemy actors
     */
    HOSTILE_TO_ENEMY,
    /**
     * Indicates that an actor can be followed
     */
    FOLLOWABLE,
    /**
     * Indicates that an actor is capable of listening to entities that emit dialogues
     */
    CAN_LISTEN,
    /**
     * Indicates that an actor is capable of buying
     */
    CAN_BUY,
    /**
     * Indicates that an Actor is capable of using a Teleportation Circle
     */
    CAN_TELEPORT,
    /**
     * Indicates that an entity has been domesticated
     */
    DOMESTICATED
}
