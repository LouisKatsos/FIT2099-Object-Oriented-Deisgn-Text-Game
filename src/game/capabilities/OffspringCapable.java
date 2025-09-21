package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An interface for actors that are capable of reproducing.
 * Implementing classes define the behavior of creating offspring and determining
 * whether reproduction is possible based on game conditions.
 * 
 * Created by:
 * @author Vincent Ngo
 */
public interface OffspringCapable {

    /**
     * Creates offspring for the actor.
     * 
     * @param actor the actor that is reproducing
     * @param map the game map where the reproduction is happening
     */
    void createOffspring(Actor actor, GameMap map);

    /**
     * Determines if the actor can reproduce based on whether conditions are met.
     * 
     * @param map the game map where the check is taking place
     * @return true if the actor can reproduce, false otherwise
     */
    boolean canReproduce(GameMap map);
}
