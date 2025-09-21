package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface representing the capability
 * of an actor to hatch from an egg.
 * 
 * Created by:
 * @author Vincent Ngo
 */
public interface Hatchable {

    /**
     * Hatches the egg at the specified location.
     * 
     * @param location The location where the egg should hatch.
     */
    void hatch(Location location);

    /**
     * Applies the effects to an actor who consumes the egg.
     * 
     * @param actor The actor that has eaten the egg.
     */
    void eggEatEffects(Actor actor);

    /**
     * Determines whether the egg can hatch at the current location.
     * 
     * @param currentEggLocation The location of the egg to check hatching conditions.
     * @return true if the egg can hatch, false otherwise.
     */
    boolean canHatch(Location currentEggLocation);
}
