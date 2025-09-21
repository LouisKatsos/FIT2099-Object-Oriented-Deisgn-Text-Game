package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * Interface for NPCs that are Hostile.
 *
 * @author Anthony Wilson
 */
public interface Hostile {
    /**
     * Determine whether a target Actor may be attacked.
     * 
     * @param target target actor to attack
     * @return true if the target can be attacked; false otherwise
     */
    boolean canAttack(Actor target);
}
