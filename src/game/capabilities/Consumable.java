package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An interface for entities that can be consumed by an {@link Actor}.
 * Implementing classes define the behavior that occurs when they are consumed,
 * such as applying effects or being removed from inventory.
 * 
 * Created by:
 * @author Vincent Ngo
 */
public interface Consumable {

    /**
     * Defines the effect of consuming this object.
     * 
     * @param actor the actor consuming the object
     * @param map the game map on which the consumption occurs
     */
    void consume(Actor actor, GameMap map);
}
